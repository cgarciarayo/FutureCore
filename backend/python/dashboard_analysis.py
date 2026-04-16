import json
import sys
from datetime import date

import pandas as pd


def build_empty_response():
    return {
        "employees": {
            "topSeniorityEmployees": [],
            "topRecentEmployees": [],
            "seniorityDistribution": [],
            "registrationsByYear": [],
            "deregistrationsByYear": [],
            "highestGrowthYears": [],
            "highestDecreaseYears": [],
            "maritalStatusDistribution": [],
            "ageDistribution": [],
            "averageAge": 0.0,
            "ageStandardDeviation": 0.0
        },
        "projects": {
            "activeProjects": 0,
            "finishedProjects": 0,
            "totalProjects": 0,
            "durationDistribution": [],
            "projectsByPlace": []
        },
        "employeesProjects": {
            "projectsPerEmployeeDistribution": [],
            "topProjectsByEmployees": [],
            "projectsWithoutAssignments": []
        }
    }


def parse_date_column(dataframe, column_name):
    if column_name in dataframe.columns:
        dataframe[column_name] = pd.to_datetime(dataframe[column_name], errors="coerce")


def calculate_age(birth_date, today):
    if pd.isna(birth_date):
        return None

    years = today.year - birth_date.year
    if (today.month, today.day) < (birth_date.month, birth_date.day):
        years -= 1

    return years


def calculate_years_between(start_date, end_date):
    if pd.isna(start_date) or pd.isna(end_date):
        return 0

    years = end_date.year - start_date.year
    if (end_date.month, end_date.day) < (start_date.month, start_date.day):
        years -= 1

    return years


def label_value_list_from_series(series):
    return [
        {
            "label": str(index),
            "value": int(value)
        }
        for index, value in series.items()
    ]


def main():
    if len(sys.argv) < 2:
        print(json.dumps(build_empty_response()))
        return

    input_file_path = sys.argv[1]

    with open(input_file_path, "r", encoding="utf-8") as file:
        input_data = json.load(file)

    employees_df = pd.DataFrame(input_data.get("employees", []))
    projects_df = pd.DataFrame(input_data.get("projects", []))
    employee_projects_df = pd.DataFrame(input_data.get("employeeProjects", []))

    response = build_empty_response()
    today = pd.Timestamp(date.today())

    if not employees_df.empty:
        parse_date_column(employees_df, "birthDate")
        parse_date_column(employees_df, "registrationDate")
        parse_date_column(employees_df, "deregistrationDate")

        employees_df["fullName"] = (
            employees_df["name"].fillna("")
            + " "
            + employees_df["firstSurname"].fillna("")
            + " "
            + employees_df["secondSurname"].fillna("")
        ).str.strip()

        employees_df["age"] = employees_df["birthDate"].apply(lambda value: calculate_age(value, today))
        employees_df["seniorityYears"] = employees_df.apply(
            lambda row: calculate_years_between(
                row["registrationDate"],
                row["deregistrationDate"] if pd.notna(row["deregistrationDate"]) else today
            ),
            axis=1
        )

        top_seniority = employees_df.sort_values(by="seniorityYears", ascending=False).head(5)
        response["employees"]["topSeniorityEmployees"] = [
            {
                "id": int(row["id"]),
                "fullName": row["fullName"],
                "years": int(row["seniorityYears"])
            }
            for _, row in top_seniority.iterrows()
        ]

        top_recent = employees_df.sort_values(by="seniorityYears", ascending=True).head(5)
        response["employees"]["topRecentEmployees"] = [
            {
                "id": int(row["id"]),
                "fullName": row["fullName"],
                "years": int(row["seniorityYears"])
            }
            for _, row in top_recent.iterrows()
        ]

        registrations_by_year = (
            employees_df.dropna(subset=["registrationDate"])
            .assign(year=employees_df["registrationDate"].dt.year)
            .groupby("year")
            .size()
            .sort_index()
        )
        response["employees"]["registrationsByYear"] = label_value_list_from_series(registrations_by_year)

        deregistrations_df = employees_df.dropna(subset=["deregistrationDate"]).copy()
        if not deregistrations_df.empty:
            deregistrations_by_year = (
                deregistrations_df.assign(year=deregistrations_df["deregistrationDate"].dt.year)
                .groupby("year")
                .size()
                .sort_index()
            )
            response["employees"]["deregistrationsByYear"] = label_value_list_from_series(deregistrations_by_year)

        marital_status_series = employees_df["maritalStatus"].fillna("Desconocido").replace({
            "S": "Solteros",
            "C": "Casados"
        }).value_counts()
        response["employees"]["maritalStatusDistribution"] = label_value_list_from_series(marital_status_series)

        valid_ages = employees_df["age"].dropna()
        if not valid_ages.empty:
            response["employees"]["averageAge"] = round(float(valid_ages.mean()), 2)
            response["employees"]["ageStandardDeviation"] = round(float(valid_ages.std(ddof=0)), 2)

            age_bins = [18, 25, 35, 45, 55, 200]
            age_labels = ["18-25", "26-35", "36-45", "46-55", "56+"]
            age_ranges = pd.cut(valid_ages, bins=age_bins, labels=age_labels, include_lowest=True)
            age_distribution = age_ranges.value_counts().sort_index()
            response["employees"]["ageDistribution"] = label_value_list_from_series(age_distribution)

            seniority_bins = [-1, 1, 3, 5, 10, 100]
            seniority_labels = ["0-1", "2-3", "4-5", "6-10", "10+"]
            seniority_ranges = pd.cut(
                employees_df["seniorityYears"],
                bins=seniority_bins,
                labels=seniority_labels,
                include_lowest=True
            )
            seniority_distribution = seniority_ranges.value_counts().sort_index()
            response["employees"]["seniorityDistribution"] = label_value_list_from_series(seniority_distribution)

        registrations_growth = registrations_by_year.copy()
        if response["employees"]["deregistrationsByYear"]:
            dereg_series = pd.Series(
                {
                    int(item["label"]): item["value"]
                    for item in response["employees"]["deregistrationsByYear"]
                }
            )
            net_growth = registrations_growth.subtract(dereg_series, fill_value=0).sort_values(ascending=False)
        else:
            net_growth = registrations_growth.sort_values(ascending=False)

        if not net_growth.empty:
            highest_growth = net_growth.head(2)
            highest_decrease = net_growth.sort_values().head(2)

            response["employees"]["highestGrowthYears"] = [
                {
                    "year": int(index),
                    "value": int(value)
                }
                for index, value in highest_growth.items()
            ]

            response["employees"]["highestDecreaseYears"] = [
                {
                    "year": int(index),
                    "value": int(value)
                }
                for index, value in highest_decrease.items()
            ]

    if not projects_df.empty:
        parse_date_column(projects_df, "startDate")
        parse_date_column(projects_df, "endDate")
        parse_date_column(projects_df, "deregistrationDate")

        response["projects"]["totalProjects"] = int(len(projects_df))
        response["projects"]["activeProjects"] = int(
            projects_df[
                projects_df["deregistrationDate"].isna() & projects_df["endDate"].isna()
            ].shape[0]
        )
        response["projects"]["finishedProjects"] = int(
            projects_df[projects_df["endDate"].notna()].shape[0]
        )

        projects_df["place"] = projects_df["place"].fillna("Sin lugar")
        projects_by_place = projects_df["place"].value_counts()
        response["projects"]["projectsByPlace"] = label_value_list_from_series(projects_by_place)

        projects_df["effectiveEndDate"] = projects_df["endDate"].fillna(today)
        projects_df["durationDays"] = (
            projects_df["effectiveEndDate"] - projects_df["startDate"]
        ).dt.days

        duration_bins = [-1, 30, 90, 180, 365, 100000]
        duration_labels = ["0-30 dias", "31-90 dias", "91-180 dias", "181-365 dias", "365+ dias"]
        duration_ranges = pd.cut(
            projects_df["durationDays"],
            bins=duration_bins,
            labels=duration_labels,
            include_lowest=True
        )
        duration_distribution = duration_ranges.value_counts().sort_index()
        response["projects"]["durationDistribution"] = label_value_list_from_series(duration_distribution)

    if not employee_projects_df.empty:
        parse_date_column(employee_projects_df, "registrationDate")

    if not employee_projects_df.empty and not employees_df.empty:
        active_employees_df = employees_df[employees_df["deregistrationDate"].isna()].copy()
        active_assignments_df = employee_projects_df[
            employee_projects_df["employeeId"].isin(active_employees_df["id"])
        ].copy()

        if not active_assignments_df.empty:
            projects_per_employee = active_assignments_df.groupby("employeeId").size()
            projects_per_employee_distribution = projects_per_employee.value_counts().sort_index()

            response["employeesProjects"]["projectsPerEmployeeDistribution"] = [
                {
                    "label": f"{int(index)} proyecto(s)",
                    "value": int(value)
                }
                for index, value in projects_per_employee_distribution.items()
            ]

    if not employee_projects_df.empty and not projects_df.empty:
        project_assignment_totals = employee_projects_df.groupby("projectId").size().reset_index(name="totalEmployees")

        projects_with_totals = projects_df.merge(
            project_assignment_totals,
            how="left",
            left_on="id",
            right_on="projectId"
        )

        projects_with_totals["totalEmployees"] = projects_with_totals["totalEmployees"].fillna(0)

        top_projects = projects_with_totals.sort_values(
            by="totalEmployees",
            ascending=False
        ).head(5)

        response["employeesProjects"]["topProjectsByEmployees"] = [
            {
                "id": int(row["id"]),
                "description": row["description"],
                "totalEmployees": int(row["totalEmployees"])
            }
            for _, row in top_projects.iterrows()
        ]

        projects_without_assignments = projects_with_totals[
            projects_with_totals["totalEmployees"] == 0
        ]["description"].sort_values()

        response["employeesProjects"]["projectsWithoutAssignments"] = [
            str(description)
            for description in projects_without_assignments.tolist()
        ]

    print(json.dumps(response, ensure_ascii=False))


if __name__ == "__main__":
    main()