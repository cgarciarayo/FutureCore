<template>
  <section class="projects-view">
    <div class="page-card">
      <div class="section-header">
        <div>
          <h2 class="page-title">{{ t('projects.title') }}</h2>
          <p class="page-subtitle">
            {{ t('projects.subtitle') }}
          </p>
        </div>

        <div class="header-actions">
          <button class="success-btn" @click="openCreateModal">
            {{ t('projects.createButton') }}
          </button>

          <button class="primary-btn" @click="loadProjects">
            {{ t('common.reload') }}
          </button>
        </div>
      </div>
    </div>

    <div v-if="isLoading" class="soft-panel">
      {{ t('projects.loading') }}
    </div>

    <ProjectsTable
      v-else
      :projects="projects"
      @edit="openEditModal"
      @deactivate="handleDeactivateProject"
    />

    <BasePagination
      v-if="!isLoading"
      :page="pagination.page"
      :size="pagination.size"
      :total-pages="pagination.totalPages"
      :total-elements="pagination.totalElements"
      :first="pagination.first"
      :last="pagination.last"
      @change-page="handlePageChange"
      @change-size="handleSizeChange"
    />

    <BaseModal v-if="isCreateModalOpen" :title="t('projects.createModalTitle')" @close="closeCreateModal">
      <ProjectForm
        @save="handleCreateProject"
        @cancel="closeCreateModal"
      />
    </BaseModal>

    <BaseModal v-if="isEditModalOpen" :title="t('projects.editModalTitle')" @close="closeEditModal">
      <ProjectForm
        :initial-data="selectedProject"
        @save="handleUpdateProject"
        @cancel="closeEditModal"
      />
    </BaseModal>
  </section>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import BaseModal from '@/components/common/BaseModal.vue'
import BasePagination from '@/components/common/BasePagination.vue'
import ProjectForm from '@/components/projects/ProjectForm.vue'
import ProjectsTable from '@/components/projects/ProjectsTable.vue'
import {
  createProject,
  deactivateProject,
  getProjects,
  updateProject,
} from '@/api/projectsApi'
import {
  showDeleteConfirmAlert,
  showErrorAlert,
  showSuccessAlert,
} from '@/utils/alerts'

const { t } = useI18n()
const projects = ref([])
const isLoading = ref(false)
const isCreateModalOpen = ref(false)
const isEditModalOpen = ref(false)
const selectedProject = ref(null)

const pagination = reactive({
  page: 0,
  size: 5,
  totalPages: 0,
  totalElements: 0,
  first: true,
  last: true,
})

async function loadProjects() {
  try {
    isLoading.value = true
    const response = await getProjects(pagination.page, pagination.size)

    projects.value = response.data.content
    pagination.page = response.data.page
    pagination.size = response.data.size
    pagination.totalPages = response.data.totalPages
    pagination.totalElements = response.data.totalElements
    pagination.first = response.data.first
    pagination.last = response.data.last
  } catch (error) {
    console.error('Error al cargar proyectos:', error)
    await showErrorAlert(t('projects.loadError'))
  } finally {
    isLoading.value = false
  }
}

function openCreateModal() {
  isCreateModalOpen.value = true
}

function closeCreateModal() {
  isCreateModalOpen.value = false
}

function openEditModal(project) {
  selectedProject.value = { ...project }
  isEditModalOpen.value = true
}

function closeEditModal() {
  isEditModalOpen.value = false
  selectedProject.value = null
}

function handlePageChange(newPage) {
  pagination.page = newPage
  loadProjects()
}

function handleSizeChange(newSize) {
  pagination.size = newSize
  pagination.page = 0
  loadProjects()
}

async function handleCreateProject(projectData) {
  try {
    await createProject(projectData)
    closeCreateModal()
    await showSuccessAlert(t('projects.createSuccess'))
    pagination.page = 0
    await loadProjects()
  } catch (error) {
    console.error('Error al crear proyecto:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('projects.createError'))
  }
}

async function handleUpdateProject(projectData) {
  try {
    await updateProject(selectedProject.value.id, projectData)
    closeEditModal()
    await showSuccessAlert(t('projects.updateSuccess'))
    await loadProjects()
  } catch (error) {
    console.error('Error al actualizar proyecto:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('projects.updateError'))
  }
}

async function handleDeactivateProject(project) {
  const result = await showDeleteConfirmAlert(
    t('projects.deactivateConfirm', { description: project.description }),
  )

  if (!result.isConfirmed) {
    return
  }

  try {
    await deactivateProject(project.id)
    await showSuccessAlert(t('projects.deactivateSuccess'))

    if (projects.value.length === 1 && pagination.page > 0) {
      pagination.page -= 1
    }

    await loadProjects()
  } catch (error) {
    console.error('Error al dar de baja al proyecto:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('projects.deactivateError'))
  }
}

onMounted(() => {
  loadProjects()
})
</script>

<style scoped>
.projects-view {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.header-actions {
  display: flex;
  gap: 0.75rem;
  flex-wrap: wrap;
}
</style>