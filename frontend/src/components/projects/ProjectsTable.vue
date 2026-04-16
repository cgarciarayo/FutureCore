<template>
  <div class="projects-table-wrapper">
    <table class="projects-table">
      <thead>
        <tr>
          <th>{{ t('projects.table.description') }}</th>
          <th>{{ t('projects.table.startDate') }}</th>
          <th>{{ t('projects.table.endDate') }}</th>
          <th>{{ t('projects.table.place') }}</th>
          <th>{{ t('projects.table.observations') }}</th>
          <th>{{ t('common.actions') }}</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="project in projects" :key="project.id">
          <td>{{ project.description }}</td>
          <td>{{ project.startDate }}</td>
          <td>{{ project.endDate || t('common.dash') }}</td>
          <td>{{ project.place }}</td>
          <td>{{ project.observations || t('common.dash') }}</td>
          <td>
            <div class="actions-cell">
              <button
                class="edit-button"
                type="button"
                @click="$emit('edit', project)"
              >
                {{ t('common.edit') }}
              </button>

              <button
                class="delete-button"
                type="button"
                @click="$emit('deactivate', project)"
              >
                X
              </button>
            </div>
          </td>
        </tr>

        <tr v-if="projects.length === 0">
          <td colspan="6" class="empty-row">{{ t('projects.table.empty') }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

defineProps({
  projects: {
    type: Array,
    required: true,
  },
})

defineEmits(['edit', 'deactivate'])

const { t } = useI18n()
</script>

<style scoped>
.projects-table-wrapper {
  overflow-x: auto;
  background-color: var(--color-white);
  border: 1px solid var(--color-border);
  border-radius: 18px;
  box-shadow: var(--shadow-soft);
}

.projects-table {
  width: 100%;
  border-collapse: collapse;
}

.projects-table th,
.projects-table td {
  padding: 1rem;
  border-bottom: 1px solid #edf2f7;
  text-align: left;
  font-size: 0.95rem;
  vertical-align: middle;
}

.projects-table th {
  background-color: #f8fbfe;
  color: var(--color-dark);
  font-weight: 800;
}

.projects-table tbody tr:hover {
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