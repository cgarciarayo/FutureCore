<template>
  <section class="employees-view">
    <div class="page-card">
      <div class="section-header">
        <div>
          <h2 class="page-title">{{ t('employees.title') }}</h2>
          <p class="page-subtitle">
            {{ t('employees.subtitle') }}
          </p>
        </div>

        <div class="header-actions">
          <button class="success-btn" @click="openCreateModal">
            {{ t('employees.createButton') }}
          </button>

          <button class="primary-btn" @click="loadEmployees">
            {{ t('common.reload') }}
          </button>
        </div>
      </div>
    </div>

    <div v-if="isLoading" class="soft-panel">
      {{ t('employees.loading') }}
    </div>

    <EmployeesTable
      v-else
      :employees="employees"
      @edit="openEditModal"
      @deactivate="handleDeactivateEmployee"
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

    <BaseModal v-if="isCreateModalOpen" :title="t('employees.createModalTitle')" @close="closeCreateModal">
      <EmployeeForm
        @save="handleCreateEmployee"
        @cancel="closeCreateModal"
      />
    </BaseModal>

    <BaseModal v-if="isEditModalOpen" :title="t('employees.editModalTitle')" @close="closeEditModal">
      <EmployeeForm
        :initial-data="selectedEmployee"
        @save="handleUpdateEmployee"
        @cancel="closeEditModal"
      />
    </BaseModal>
  </section>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import EmployeesTable from '@/components/employees/EmployeesTable.vue'
import EmployeeForm from '@/components/employees/EmployeeForm.vue'
import BaseModal from '@/components/common/BaseModal.vue'
import BasePagination from '@/components/common/BasePagination.vue'
import {
  createEmployee,
  deactivateEmployee,
  getEmployees,
  updateEmployee,
} from '@/api/employeesApi'
import {
  showDeleteConfirmAlert,
  showErrorAlert,
  showSuccessAlert,
} from '@/utils/alerts'

const { t } = useI18n()
const employees = ref([])
const isLoading = ref(false)
const isCreateModalOpen = ref(false)
const isEditModalOpen = ref(false)
const selectedEmployee = ref(null)

const pagination = reactive({
  page: 0,
  size: 5,
  totalPages: 0,
  totalElements: 0,
  first: true,
  last: true,
})

async function loadEmployees() {
  try {
    isLoading.value = true
    const response = await getEmployees(pagination.page, pagination.size)

    employees.value = response.data.content
    pagination.page = response.data.page
    pagination.size = response.data.size
    pagination.totalPages = response.data.totalPages
    pagination.totalElements = response.data.totalElements
    pagination.first = response.data.first
    pagination.last = response.data.last
  } catch (error) {
    console.error('Error al cargar empleados:', error)
    await showErrorAlert(t('employees.loadError'))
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

function openEditModal(employee) {
  selectedEmployee.value = { ...employee }
  isEditModalOpen.value = true
}

function closeEditModal() {
  isEditModalOpen.value = false
  selectedEmployee.value = null
}

function handlePageChange(newPage) {
  pagination.page = newPage
  loadEmployees()
}

function handleSizeChange(newSize) {
  pagination.size = newSize
  pagination.page = 0
  loadEmployees()
}

async function handleCreateEmployee(employeeData) {
  try {
    await createEmployee(employeeData)
    closeCreateModal()
    await showSuccessAlert(t('employees.createSuccess'))
    pagination.page = 0
    await loadEmployees()
  } catch (error) {
    console.error('Error al crear empleado:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('employees.createError'))
  }
}

async function handleUpdateEmployee(employeeData) {
  try {
    await updateEmployee(selectedEmployee.value.id, employeeData)
    closeEditModal()
    await showSuccessAlert(t('employees.updateSuccess'))
    await loadEmployees()
  } catch (error) {
    console.error('Error al actualizar empleado:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('employees.updateError'))
  }
}

async function handleDeactivateEmployee(employee) {
  const fullName = `${employee.name} ${employee.firstSurname} ${employee.secondSurname}`
  const result = await showDeleteConfirmAlert(
    t('employees.deactivateConfirm', { name: fullName }),
  )

  if (!result.isConfirmed) {
    return
  }

  try {
    await deactivateEmployee(employee.id)
    await showSuccessAlert(t('employees.deactivateSuccess'))

    if (employees.value.length === 1 && pagination.page > 0) {
      pagination.page -= 1
    }

    await loadEmployees()
  } catch (error) {
    console.error('Error al dar de baja al empleado:', error)
    const backendMessage = error.response?.data?.message
    await showErrorAlert(backendMessage || t('employees.deactivateError'))
  }
}

onMounted(() => {
  loadEmployees()
})
</script>

<style scoped>
.employees-view {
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