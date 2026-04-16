<template>
  <section class="dashboard-view">
    <div class="page-card hero-panel">
      <div class="hero-content">
        <div class="hero-copy">
          <p class="hero-kicker">{{ t('dashboard.heroKicker') }}</p>
          <h2 class="page-title">{{ t('dashboard.heroTitle') }}</h2>
          <p class="page-subtitle">
            {{ t('dashboard.heroSubtitle') }}
          </p>
        </div>

        <div class="hero-badge">
          <span class="hero-badge-label">{{ t('dashboard.heroBadge') }}</span>
        </div>
      </div>
    </div>

    <div v-if="isLoading" class="soft-panel">
      {{ t('dashboard.loading') }}
    </div>

    <template v-else-if="dashboardData">
      <div class="insights-grid">
        <div class="page-card insight-card">
          <p class="insight-label">{{ t('dashboard.insightsPrimaryLabel') }}</p>
          <h3 class="insight-title">{{ primaryInsight.title }}</h3>
          <p class="insight-text">{{ primaryInsight.text }}</p>
        </div>

        <div class="page-card insight-card">
          <p class="insight-label">{{ t('dashboard.insightsWorkforceLabel') }}</p>
          <h3 class="insight-title">{{ workforceInsight.title }}</h3>
          <p class="insight-text">{{ workforceInsight.text }}</p>
        </div>

        <div class="page-card insight-card warning-insight">
          <p class="insight-label">{{ t('dashboard.insightsAnomalyLabel') }}</p>
          <h3 class="insight-title">{{ anomalyInsight.title }}</h3>
          <p class="insight-text">{{ anomalyInsight.text }}</p>
        </div>
      </div>

      <div class="kpi-grid">
        <div class="page-card kpi-card primary-kpi">
          <div class="kpi-top">
            <p class="kpi-label">{{ t('dashboard.kpiEmployees') }}</p>
            <span class="kpi-chip">{{ t('dashboard.chipGlobal') }}</span>
          </div>
          <h3 class="kpi-value">{{ totalEmployees }}</h3>
          <p class="kpi-foot">{{ t('dashboard.kpiEmployeesFoot') }}</p>
        </div>

        <div class="page-card kpi-card">
          <div class="kpi-top">
            <p class="kpi-label">{{ t('dashboard.kpiProjectsActive') }}</p>
            <span class="kpi-chip">{{ t('dashboard.chipStatus') }}</span>
          </div>
          <h3 class="kpi-value">{{ dashboardData.projects.activeProjects }}</h3>
          <p class="kpi-foot">{{ t('dashboard.kpiProjectsActiveFoot') }}</p>
        </div>

        <div class="page-card kpi-card">
          <div class="kpi-top">
            <p class="kpi-label">{{ t('dashboard.kpiProjectsFinished') }}</p>
            <span class="kpi-chip">{{ t('dashboard.chipHistory') }}</span>
          </div>
          <h3 class="kpi-value">{{ dashboardData.projects.finishedProjects }}</h3>
          <p class="kpi-foot">{{ t('dashboard.kpiProjectsFinishedFoot') }}</p>
        </div>

        <div class="page-card kpi-card">
          <div class="kpi-top">
            <p class="kpi-label">{{ t('dashboard.kpiAverageAge') }}</p>
            <span class="kpi-chip">{{ t('dashboard.chipEmployees') }}</span>
          </div>
          <h3 class="kpi-value">{{ formattedAverageAge }}</h3>
          <p class="kpi-foot">{{ t('dashboard.kpiAverageAgeFoot') }}</p>
        </div>
      </div>

      <div class="dashboard-grid">
        <HorizontalBarChartCard
          :title="t('dashboard.topSeniority')"
          :chart-data="dashboardData.employees.topSeniorityEmployees"
          dataset-label="Años"
          label-key="fullName"
          value-key="years"
        />

        <HorizontalBarChartCard
          :title="t('dashboard.topRecent')"
          :chart-data="dashboardData.employees.topRecentEmployees"
          dataset-label="Años"
          label-key="fullName"
          value-key="years"
        />

        <BarChartCard
          :title="t('dashboard.maritalStatus')"
          :chart-data="dashboardData.employees.maritalStatusDistribution"
          :dataset-label="t('dashboard.chipEmployees')"
        />

        <BarChartCard
          :title="t('dashboard.ageDistribution')"
          :chart-data="dashboardData.employees.ageDistribution"
          :dataset-label="t('dashboard.chipEmployees')"
        />

        <BarChartCard
          :title="t('dashboard.seniorityDistribution')"
          :chart-data="dashboardData.employees.seniorityDistribution"
          :dataset-label="t('dashboard.chipEmployees')"
        />

        <BarChartCard
          :title="t('dashboard.registrationsByYear')"
          :chart-data="dashboardData.employees.registrationsByYear"
          dataset-label="Altas"
        />

        <BarChartCard
          :title="t('dashboard.deregistrationsByYear')"
          :chart-data="dashboardData.employees.deregistrationsByYear"
          dataset-label="Bajas"
        />

        <BarChartCard
          :title="t('dashboard.projectsByPlace')"
          :chart-data="dashboardData.projects.projectsByPlace"
          dataset-label="Proyectos"
        />

        <BarChartCard
          :title="t('dashboard.projectDuration')"
          :chart-data="dashboardData.projects.durationDistribution"
          dataset-label="Proyectos"
        />

        <BarChartCard
          :title="t('dashboard.assignmentsPerEmployee')"
          :chart-data="dashboardData.employeesProjects.projectsPerEmployeeDistribution"
          :dataset-label="t('dashboard.chipEmployees')"
        />

        <HorizontalBarChartCard
          :title="t('dashboard.topProjectsByEmployees')"
          :chart-data="dashboardData.employeesProjects.topProjectsByEmployees"
          dataset-label="Asignaciones"
          label-key="description"
          value-key="totalEmployees"
        />

        <div class="page-card dashboard-card trend-card">
          <div class="section-head">
            <h3>{{ t('dashboard.growthAndDecrease') }}</h3>
            <span class="section-tag">{{ t('dashboard.evolutionTag') }}</span>
          </div>

          <div class="mini-summary-block">
            <p class="mini-summary-title">{{ t('dashboard.greatestGrowth') }}</p>

            <div
              v-for="item in dashboardData.employees.highestGrowthYears"
              :key="`growth-${item.year}`"
              class="metric-row"
            >
              <span class="metric-title">{{ item.year }}</span>
              <strong class="metric-value positive-value">{{ formatSignedValue(item.value) }}</strong>
            </div>

            <div
              v-if="!dashboardData.employees.highestGrowthYears?.length"
              class="empty-message small-empty"
            >
              {{ t('common.noData') }}
            </div>
          </div>

          <div class="mini-summary-block">
            <p class="mini-summary-title">{{ t('dashboard.greatestDecrease') }}</p>

            <div
              v-for="item in dashboardData.employees.highestDecreaseYears"
              :key="`decrease-${item.year}`"
              class="metric-row"
            >
              <span class="metric-title">{{ item.year }}</span>
              <strong class="metric-value negative-value">{{ formatSignedValue(item.value) }}</strong>
            </div>

            <div
              v-if="!dashboardData.employees.highestDecreaseYears?.length"
              class="empty-message small-empty"
            >
              {{ t('common.noData') }}
            </div>
          </div>
        </div>
      </div>

      <div class="summary-grid">
        <div class="page-card summary-card">
          <div class="section-head">
            <h3>{{ t('dashboard.summaryTitle') }}</h3>
            <span class="section-tag">{{ t('dashboard.summaryTag') }}</span>
          </div>

          <div class="metric-row">
            <span class="metric-title">{{ t('dashboard.kpiAverageAge') }}</span>
            <strong class="metric-value">{{ formattedAverageAge }}</strong>
          </div>

          <div class="metric-row">
            <span class="metric-title">{{ t('dashboard.stdDeviation') }}</span>
            <strong class="metric-value">{{ formattedAgeStandardDeviation }}</strong>
          </div>

          <div class="metric-row">
            <span class="metric-title">{{ t('dashboard.totalProjects') }}</span>
            <strong class="metric-value">{{ dashboardData.projects.totalProjects }}</strong>
          </div>

          <div class="metric-row">
            <span class="metric-title">{{ t('dashboard.kpiProjectsActive') }}</span>
            <strong class="metric-value">{{ dashboardData.projects.activeProjects }}</strong>
          </div>

          <div class="metric-row">
            <span class="metric-title">{{ t('dashboard.kpiProjectsFinished') }}</span>
            <strong class="metric-value">{{ dashboardData.projects.finishedProjects }}</strong>
          </div>
        </div>

        <div class="page-card summary-card anomaly-card">
          <div class="section-head">
            <h3>{{ t('dashboard.anomalyTitle') }}</h3>
            <span class="section-tag anomaly-tag">{{ t('dashboard.anomalyTag') }}</span>
          </div>

          <div
            v-if="dashboardData.employeesProjects.projectsWithoutAssignments.length === 0"
            class="empty-message"
          >
            {{ t('dashboard.anomalyClearText') }}
          </div>

          <div
            v-for="project in dashboardData.employeesProjects.projectsWithoutAssignments"
            v-else
            :key="project"
            class="metric-row"
          >
            <span class="metric-title">{{ project }}</span>
          </div>
        </div>
      </div>
    </template>
  </section>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import { getDashboardAnalysis } from '@/api/analysisApi'
import BarChartCard from '@/components/dashboard/BarChartCard.vue'
import HorizontalBarChartCard from '@/components/dashboard/HorizontalBarChartCard.vue'
import { showErrorAlert } from '@/utils/alerts'

const { t } = useI18n()
const dashboardData = ref(null)
const isLoading = ref(false)

const totalEmployees = computed(() => {
  if (!dashboardData.value?.employees?.maritalStatusDistribution) {
    return 0
  }

  return dashboardData.value.employees.maritalStatusDistribution.reduce(
    (total, item) => total + item.value,
    0,
  )
})

const formattedAverageAge = computed(() => {
  const value = dashboardData.value?.employees?.averageAge

  if (value === null || value === undefined) {
    return '0'
  }

  return Number(value).toFixed(1)
})

const formattedAgeStandardDeviation = computed(() => {
  const value = dashboardData.value?.employees?.ageStandardDeviation

  if (value === null || value === undefined) {
    return '0'
  }

  return Number(value).toFixed(1)
})

const primaryInsight = computed(() => {
  const activeProjects = dashboardData.value?.projects?.activeProjects ?? 0
  const finishedProjects = dashboardData.value?.projects?.finishedProjects ?? 0
  const topPlace = dashboardData.value?.projects?.projectsByPlace?.[0]?.label ?? 'Sin datos'

  if (activeProjects >= finishedProjects) {
    return {
      title: t('dashboard.insightActiveTitle'),
      text: t('dashboard.insightActiveText', { place: topPlace }),
    }
  }

  return {
    title: t('dashboard.insightClosedTitle'),
    text: t('dashboard.insightClosedText', { place: topPlace }),
  }
})

const workforceInsight = computed(() => {
  const averageAge = formattedAverageAge.value
  const seniorityTop = dashboardData.value?.employees?.topSeniorityEmployees?.[0]

  if (seniorityTop) {
    return {
      title: t('dashboard.workforceTitle'),
      text: t('dashboard.workforceText', {
        age: averageAge,
        name: seniorityTop.fullName,
        years: seniorityTop.years,
      }),
    }
  }

  return {
    title: t('dashboard.workforceSimpleTitle'),
    text: t('dashboard.workforceSimpleText', { age: averageAge }),
  }
})

const anomalyInsight = computed(() => {
  const projectsWithoutAssignments =
    dashboardData.value?.employeesProjects?.projectsWithoutAssignments?.length ?? 0

  if (projectsWithoutAssignments > 0) {
    return {
      title: t('dashboard.anomalyDetectedTitle'),
      text: t('dashboard.anomalyDetectedText', { count: projectsWithoutAssignments }),
    }
  }

  return {
    title: t('dashboard.anomalyClearTitle'),
    text: t('dashboard.anomalyClearText'),
  }
})

function formatSignedValue(value) {
  if (value > 0) {
    return `+${value}`
  }

  return `${value}`
}

async function loadDashboardAnalysis() {
  try {
    isLoading.value = true
    const response = await getDashboardAnalysis()
    dashboardData.value = response.data
  } catch (error) {
    console.error('Error al cargar el análisis del dashboard:', error)
    await showErrorAlert(t('dashboard.loadError'))
  } finally {
    isLoading.value = false
  }
}

onMounted(() => {
  loadDashboardAnalysis()
})
</script>

<style scoped>
.dashboard-view {
  display: flex;
  flex-direction: column;
  gap: 1.35rem;
}

.hero-panel {
  position: relative;
  overflow: hidden;
  padding: 2rem 2.2rem;
  background:
    radial-gradient(circle at top right, rgba(2, 140, 245, 0.12) 0%, transparent 30%),
    linear-gradient(135deg, rgba(2, 111, 193, 0.08) 0%, rgba(212, 241, 255, 0.55) 55%, #ffffff 100%);
  border: 1px solid rgba(2, 111, 193, 0.08);
  box-shadow: 0 18px 40px rgba(0, 16, 33, 0.06);
}

.hero-content {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 1.25rem;
}

.hero-copy {
  max-width: 820px;
}

.hero-kicker {
  margin: 0 0 0.35rem 0;
  font-size: 0.82rem;
  font-weight: 800;
  text-transform: uppercase;
  letter-spacing: 0.08em;
  color: var(--color-primary);
}

.hero-badge {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 190px;
  padding: 0.95rem 1.15rem;
  border-radius: 18px;
  background: linear-gradient(135deg, #026fc1 0%, #028cf5 100%);
  box-shadow: 0 18px 30px rgba(2, 111, 193, 0.2);
}

.hero-badge-label {
  color: #ffffff;
  font-size: 0.9rem;
  font-weight: 800;
  letter-spacing: 0.03em;
}

.insights-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 1rem;
}

.insight-card {
  min-height: 210px;
  border: 1px solid rgba(2, 111, 193, 0.07);
  background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
  box-shadow: 0 14px 28px rgba(0, 16, 33, 0.04);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.insight-card:hover,
.kpi-card:hover,
.dashboard-card:hover,
.summary-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 18px 36px rgba(0, 16, 33, 0.07);
}

.warning-insight {
  border: 1px solid #ffdede;
  background: linear-gradient(135deg, #ffffff 0%, #fff8f8 100%);
}

.insight-label {
  margin: 0 0 0.55rem 0;
  font-size: 0.78rem;
  font-weight: 800;
  text-transform: uppercase;
  letter-spacing: 0.06em;
  color: var(--color-primary);
}

.insight-title {
  margin: 0 0 0.65rem 0;
  color: var(--color-dark);
  font-size: 1.08rem;
  line-height: 1.3;
}

.insight-text {
  margin: 0;
  color: var(--color-text-soft);
  line-height: 1.75;
}

.kpi-grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 1rem;
}

.kpi-card {
  min-height: 190px;
  position: relative;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  gap: 0.55rem;
  border: 1px solid rgba(2, 111, 193, 0.08);
  background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
  box-shadow: 0 14px 28px rgba(0, 16, 33, 0.04);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.primary-kpi {
  background: linear-gradient(135deg, rgba(2, 111, 193, 0.09) 0%, #ffffff 100%);
}

.kpi-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
}

.kpi-label {
  margin: 0;
  font-size: 0.94rem;
  font-weight: 700;
  color: var(--color-text-soft);
}

.kpi-chip {
  display: inline-flex;
  align-items: center;
  padding: 0.3rem 0.7rem;
  border-radius: 999px;
  background-color: #dff2ff;
  color: var(--color-primary);
  font-size: 0.75rem;
  font-weight: 800;
}

.kpi-value {
  margin: 0.1rem 0 0 0;
  font-size: 2.2rem;
  font-weight: 800;
  color: var(--color-dark);
  line-height: 1;
}

.kpi-foot {
  margin: 0;
  color: var(--color-text-soft);
  line-height: 1.55;
  font-size: 0.93rem;
}

.dashboard-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1rem;
}

.summary-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1rem;
}

.dashboard-card,
.summary-card {
  min-height: 100%;
  border: 1px solid rgba(2, 111, 193, 0.07);
  background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
  box-shadow: 0 14px 28px rgba(0, 16, 33, 0.04);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.trend-card,
.anomaly-card {
  background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
}

.section-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  margin-bottom: 1rem;
}

.dashboard-card h3,
.summary-card h3 {
  margin: 0;
  color: var(--color-dark);
}

.section-tag {
  display: inline-flex;
  align-items: center;
  padding: 0.32rem 0.76rem;
  border-radius: 999px;
  background: #eef7ff;
  color: var(--color-primary);
  font-size: 0.75rem;
  font-weight: 800;
  white-space: nowrap;
}

.anomaly-tag {
  background: #ffe7e7;
  color: #c83b3b;
}

.metric-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
  padding: 0.9rem 0;
  border-bottom: 1px solid #edf2f7;
  color: var(--color-dark);
}

.metric-title {
  color: var(--color-dark);
  line-height: 1.45;
}

.metric-value {
  color: var(--color-dark);
  font-weight: 800;
  white-space: nowrap;
}

.positive-value {
  color: #147a32;
}

.negative-value {
  color: #bb2d3b;
}

.empty-message {
  color: var(--color-text-soft);
  line-height: 1.65;
  padding-top: 0.25rem;
}

.mini-summary-block + .mini-summary-block {
  margin-top: 1.35rem;
}

.mini-summary-title {
  margin: 0 0 0.55rem 0;
  font-weight: 800;
  color: var(--color-primary);
}

.small-empty {
  margin-top: 0.5rem;
}

.anomaly-card {
  border: 1px solid #ffdede;
  background: linear-gradient(135deg, #ffffff 0%, #fff8f8 100%);
}

@media (max-width: 1200px) {
  .insights-grid,
  .kpi-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }

  .dashboard-grid,
  .summary-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 900px) {
  .hero-panel {
    padding: 1.6rem;
  }

  .insight-card,
  .kpi-card {
    min-height: auto;
  }
}

@media (max-width: 800px) {
  .hero-content {
    flex-direction: column;
    align-items: flex-start;
  }

  .hero-badge {
    min-width: auto;
    width: 100%;
    justify-content: flex-start;
  }
}

@media (max-width: 700px) {
  .insights-grid,
  .kpi-grid {
    grid-template-columns: 1fr;
  }

  .metric-row {
    flex-direction: column;
    align-items: flex-start;
  }

  .metric-value {
    white-space: normal;
  }

  .section-head {
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>