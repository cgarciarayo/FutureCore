<template>
  <div class="assignments-panel">
    <div class="page-card">
      <div class="panel-header">
        <div class="panel-field">
          <label for="projectSelect">{{ t('assignments.panel.project') }}</label>
          <select
            id="projectSelect"
            :value="selectedProjectId"
            class="select-base"
            @change="emitProjectChange"
          >
            <option value="">{{ t('assignments.panel.selectProject') }}</option>
            <option
              v-for="project in projects"
              :key="project.id"
              :value="project.id"
            >
              {{ project.description }}
            </option>
          </select>
        </div>
      </div>
    </div>

    <div v-if="assignmentData" class="page-card">
      <div class="assignment-card-header">
        <div>
          <p class="assignment-kicker">{{ t('common.selectedProject') }}</p>
          <h3>{{ assignmentData.projectDescription }}</h3>
        </div>

        <button class="success-btn" type="button" @click="$emit('save')">
          {{ t('common.saveChanges') }}
        </button>
      </div>

      <div class="employees-list">
        <label
          v-for="employee in localEmployees"
          :key="employee.employeeId"
          class="employee-item"
        >
          <div class="employee-item-text">
            <span class="employee-name">{{ employee.fullName }}</span>
            <span class="employee-role">{{ t('common.activeEmployee') }}</span>
          </div>

          <div class="employee-check">
            <span
              :class="[
                'status-chip',
                employee.assigned ? 'status-chip--success' : 'status-chip--neutral',
              ]"
            >
              {{ employee.assigned ? t('common.assigned') : t('common.unassigned') }}
            </span>

            <input
              v-model="employee.assigned"
              type="checkbox"
            />
          </div>
        </label>

        <div v-if="localEmployees.length === 0" class="empty-message">
          {{ t('assignments.panel.empty') }}
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useI18n } from 'vue-i18n'

const props = defineProps({
  projects: {
    type: Array,
    required: true,
  },
  selectedProjectId: {
    type: [String, Number],
    default: '',
  },
  assignmentData: {
    type: Object,
    default: null,
  },
  modelValue: {
    type: Array,
    default: () => [],
  },
})

const emit = defineEmits(['project-change', 'update:modelValue', 'save'])
const { t } = useI18n()

const localEmployees = computed({
  get() {
    return props.modelValue
  },
  set(value) {
    emit('update:modelValue', value)
  },
})

function emitProjectChange(event) {
  emit('project-change', event.target.value)
}
</script>

<style scoped>
.assignments-panel {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: end;
  gap: 1rem;
}

.panel-field {
  display: flex;
  flex-direction: column;
  gap: 0.45rem;
  max-width: 580px;
  width: 100%;
}

.panel-field label {
  font-size: 0.92rem;
  font-weight: 700;
  color: var(--color-dark);
}

.assignment-card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 1rem;
  flex-wrap: wrap;
  margin-bottom: 1.1rem;
}

.assignment-kicker {
  margin: 0;
  font-size: 0.82rem;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.04em;
  color: var(--color-primary);
}

.assignment-card-header h3 {
  margin: 0.25rem 0 0;
  font-size: 1.4rem;
  color: var(--color-dark);
}

.employees-list {
  display: flex;
  flex-direction: column;
  gap: 0.85rem;
}

.employee-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
  border: 1px solid #e8eef5;
  border-radius: 14px;
  padding: 1rem 1.1rem;
  background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
  transition: 0.15s ease;
}

.employee-item:hover {
  border-color: #cfe3f8;
  background: #f9fcff;
}

.employee-item-text {
  display: flex;
  flex-direction: column;
  gap: 0.22rem;
}

.employee-name {
  font-weight: 700;
  color: var(--color-dark);
}

.employee-role {
  font-size: 0.9rem;
  color: var(--color-text-soft);
}

.employee-check {
  display: flex;
  align-items: center;
  gap: 0.9rem;
}

.empty-message {
  color: var(--color-text-soft);
  padding: 0.6rem 0;
}

@media (max-width: 768px) {
  .employee-item {
    flex-direction: column;
    align-items: flex-start;
  }

  .employee-check {
    width: 100%;
    justify-content: space-between;
  }
}
</style>