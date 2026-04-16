<template>
  <div class="employees-table-wrapper">
    <table class="employees-table">
      <thead>
        <tr>
          <th>{{ t('employees.table.nif') }}</th>
          <th>{{ t('employees.table.name') }}</th>
          <th>{{ t('employees.table.firstSurname') }}</th>
          <th>{{ t('employees.table.secondSurname') }}</th>
          <th>{{ t('employees.table.birthDate') }}</th>
          <th>{{ t('employees.table.primaryPhone') }}</th>
          <th>{{ t('employees.table.email') }}</th>
          <th>{{ t('employees.table.maritalStatus') }}</th>
          <th>{{ t('employees.table.universityEducation') }}</th>
          <th>{{ t('common.actions') }}</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="employee in employees" :key="employee.id">
          <td>{{ employee.nif }}</td>
          <td>{{ employee.name }}</td>
          <td>{{ employee.firstSurname }}</td>
          <td>{{ employee.secondSurname }}</td>
          <td>{{ employee.birthDate }}</td>
          <td>{{ employee.primaryPhone }}</td>
          <td>{{ employee.email }}</td>
          <td>{{ formatMaritalStatus(employee.maritalStatus) }}</td>
          <td>{{ formatUniversityEducation(employee.universityEducation) }}</td>
          <td>
            <div class="actions-cell">
              <button
                class="edit-button"
                type="button"
                @click="$emit('edit', employee)"
              >
                {{ t('common.edit') }}
              </button>

              <button
                class="delete-button"
                type="button"
                @click="$emit('deactivate', employee)"
              >
                X
              </button>
            </div>
          </td>
        </tr>

        <tr v-if="employees.length === 0">
          <td colspan="10" class="empty-row">{{ t('employees.table.empty') }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

defineProps({
  employees: {
    type: Array,
    required: true,
  },
})

defineEmits(['edit', 'deactivate'])

const { t } = useI18n()

function formatMaritalStatus(maritalStatus) {
  return maritalStatus === 'C'
    ? t('employees.form.maritalMarried')
    : t('employees.form.maritalSingle')
}

function formatUniversityEducation(universityEducation) {
  return universityEducation === 'S'
    ? t('employees.form.educationYes')
    : t('employees.form.educationNo')
}
</script>

<style scoped>
.employees-table-wrapper {
  overflow-x: auto;
  background-color: var(--color-white);
  border: 1px solid var(--color-border);
  border-radius: 18px;
  box-shadow: var(--shadow-soft);
}

.employees-table {
  width: 100%;
  border-collapse: collapse;
}

.employees-table th,
.employees-table td {
  padding: 1rem;
  border-bottom: 1px solid #edf2f7;
  text-align: left;
  font-size: 0.95rem;
  vertical-align: middle;
}

.employees-table th {
  background-color: #f8fbfe;
  color: var(--color-dark);
  font-weight: 800;
}

.employees-table tbody tr:hover {
  background-color: #f8fbff;
}

.empty-row {
  text-align: center;
  color: var(--color-text-soft);
}

.actions-cell {
  display: flex;
  gap: 0.5rem;
}

.edit-button,
.delete-button {
  border: none;
  color: #ffffff;
  padding: 0.58rem 0.82rem;
  border-radius: 10px;
  cursor: pointer;
  font-weight: 700;
}

.edit-button {
  background-color: var(--color-warning);
}

.edit-button:hover {
  background-color: #e46f0b;
}

.delete-button {
  background-color: var(--color-danger);
}

.delete-button:hover {
  background-color: #bb2d3b;
}
</style>