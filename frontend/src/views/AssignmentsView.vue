<template>
  <section class="assignments-view">
    <div class="page-card">
      <div class="section-header">
        <div>
          <h2 class="page-title">{{ t('assignments.title') }}</h2>
          <p class="page-subtitle">
            {{ t('assignments.subtitle') }}
          </p>
        </div>
      </div>
    </div>

    <div v-if="isLoading" class="soft-panel">
      {{ t('assignments.loading') }}
    </div>

    <AssignmentsPanel
      v-else
      v-model="editableEmployees"
      :projects="projects"
      :selected-project-id="selectedProjectId"
      :assignment-data="assignmentData"
      @project-change="handleProjectChange"
      @save="handleSaveAssignments"
    />
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import AssignmentsPanel from '@/components/assignments/AssignmentsPanel.vue'
import { getProjects } from '@/api/projectsApi'
import {
  assignEmployeeToProject,
  getProjectEmployeesAssignmentStatus,
  unassignEmployeeFromProject,
} from '@/api/assignmentsApi'
import { showErrorAlert, showSuccessAlert } from '@/utils/alerts'

const { t } = useI18n()
const projects = ref([])
const selectedProjectId = ref('')
const assignmentData = ref(null)
const editableEmployees = ref([])
const originalEmployees = ref([])
const isLoading = ref(false)

async function loadProjects() {
  const response = await getProjects(0, 100)
  projects.value = response.data.content
}

async function loadAssignmentData(projectId) {
  if (!projectId) {
    assignmentData.value = null
    editableEmployees.value = []
    originalEmployees.value = []
    return
  }

  const response = await getProjectEmployeesAssignmentStatus(projectId)
  assignmentData.value = response.data
  editableEmployees.value = response.data.employees.map((employee) => ({ ...employee }))
  originalEmployees.value = response.data.employees.map((employee) => ({ ...employee }))
}

async function handleProjectChange(projectId) {
  try {
    isLoading.value = true
    selectedProjectId.value = projectId
    await loadAssignmentData(projectId)
  } catch (error) {
    console.error('Error al cargar asignaciones:', error)
    await showErrorAlert(t('assignments.loadError'))
  } finally {
    isLoading.value = false
  }
}

async function handleSaveAssignments() {
  try {
    if (!selectedProjectId.value) {
      await showErrorAlert(t('assignments.selectProjectError'))
      return
    }

    const operations = []

    editableEmployees.value.forEach((employee) => {
      const originalEmployee = originalEmployees.value.find(
        (item) => item.employeeId === employee.employeeId,
      )

      if (!originalEmployee) {
        return
      }

      if (!originalEmployee.assigned && employee.assigned) {
        operations.push(
          assignEmployeeToProject(selectedProjectId.value, employee.employeeId),
        )
      }

      if (originalEmployee.assigned && !employee.assigned) {
        operations.push(
          unassignEmployeeFromProject(selectedProjectId.value, employee.employeeId),
        )
      }
    })

    await Promise.all(operations)
    await showSuccessAlert(t('assignments.saveSuccess'))
    await loadAssignmentData(selectedProjectId.value)
  } catch (error) {
    console.error('Error al guardar asignaciones:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('assignments.saveError'))
  }
}

onMounted(async () => {
  try {
    isLoading.value = true
    await loadProjects()
  } catch (error) {
    console.error('Error al cargar proyectos para asignaciones:', error)
    await showErrorAlert(t('assignments.projectsLoadError'))
  } finally {
    isLoading.value = false
  }
})
</script>

<style scoped>
.assignments-view {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}
</style>