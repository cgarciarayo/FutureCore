<template>
  <div class="employee-form">
    <div class="form-grid">
      <div class="form-group">
        <label for="nif">{{ t('employees.form.nif') }}</label>
        <input id="nif" v-model="form.nif" class="input-base" type="text" />
      </div>

      <div class="form-group">
        <label for="name">{{ t('employees.form.name') }}</label>
        <input id="name" v-model="form.name" class="input-base" type="text" />
      </div>

      <div class="form-group">
        <label for="firstSurname">{{ t('employees.form.firstSurname') }}</label>
        <input
          id="firstSurname"
          v-model="form.firstSurname"
          class="input-base"
          type="text"
        />
      </div>

      <div class="form-group">
        <label for="secondSurname">{{ t('employees.form.secondSurname') }}</label>
        <input
          id="secondSurname"
          v-model="form.secondSurname"
          class="input-base"
          type="text"
        />
      </div>

      <div class="form-group">
        <label for="birthDate">{{ t('employees.form.birthDate') }}</label>
        <input
          id="birthDate"
          v-model="form.birthDate"
          class="input-base"
          type="date"
        />
      </div>

      <div class="form-group">
        <label for="registrationDate">{{ t('employees.form.registrationDate') }}</label>
        <input
          id="registrationDate"
          v-model="form.registrationDate"
          class="input-base"
          type="date"
        />
      </div>

      <div class="form-group">
        <label for="primaryPhone">{{ t('employees.form.primaryPhone') }}</label>
        <input
          id="primaryPhone"
          v-model="form.primaryPhone"
          class="input-base"
          type="text"
        />
      </div>

      <div class="form-group">
        <label for="secondaryPhone">{{ t('employees.form.secondaryPhone') }}</label>
        <input
          id="secondaryPhone"
          v-model="form.secondaryPhone"
          class="input-base"
          type="text"
        />
      </div>

      <div class="form-group full-width">
        <label for="email">{{ t('employees.form.email') }}</label>
        <input id="email" v-model="form.email" class="input-base" type="email" />
      </div>

      <div class="form-group">
        <label for="maritalStatus">{{ t('employees.form.maritalStatus') }}</label>
        <select id="maritalStatus" v-model="form.maritalStatus" class="select-base">
          <option value="">{{ t('common.selectOption') }}</option>
          <option value="S">{{ t('employees.form.maritalSingle') }}</option>
          <option value="C">{{ t('employees.form.maritalMarried') }}</option>
        </select>
      </div>

      <div class="form-group">
        <label for="universityEducation">{{ t('employees.form.universityEducation') }}</label>
        <select
          id="universityEducation"
          v-model="form.universityEducation"
          class="select-base"
        >
          <option value="">{{ t('common.selectOption') }}</option>
          <option value="S">{{ t('employees.form.educationYes') }}</option>
          <option value="N">{{ t('employees.form.educationNo') }}</option>
        </select>
      </div>
    </div>

    <div class="form-actions">
      <button class="secondary-btn" type="button" @click="$emit('cancel')">
        {{ t('common.cancel') }}
      </button>

      <button class="primary-btn" type="button" @click="submitForm">
        {{ props.initialData ? t('common.update') : t('common.save') }}
      </button>
    </div>
  </div>
</template>

<script setup>
import { reactive, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import { showErrorAlert } from '@/utils/alerts'

const props = defineProps({
  initialData: {
    type: Object,
    default: null,
  },
})

const emit = defineEmits(['save', 'cancel'])
const { t } = useI18n()

const form = reactive({
  nif: '',
  name: '',
  firstSurname: '',
  secondSurname: '',
  birthDate: '',
  registrationDate: '',
  primaryPhone: '',
  secondaryPhone: '',
  email: '',
  maritalStatus: '',
  universityEducation: '',
})

function fillForm(data) {
  form.nif = data?.nif || ''
  form.name = data?.name || ''
  form.firstSurname = data?.firstSurname || ''
  form.secondSurname = data?.secondSurname || ''
  form.birthDate = data?.birthDate || ''
  form.registrationDate = data?.registrationDate || ''
  form.primaryPhone = data?.primaryPhone || ''
  form.secondaryPhone = data?.secondaryPhone || ''
  form.email = data?.email || ''
  form.maritalStatus = data?.maritalStatus || ''
  form.universityEducation = data?.universityEducation || ''
}

watch(
  () => props.initialData,
  (newValue) => {
    fillForm(newValue)
  },
  { immediate: true },
)

function validateForm() {
  const requiredValues = [
    form.nif,
    form.name,
    form.firstSurname,
    form.secondSurname,
    form.birthDate,
    form.registrationDate,
    form.primaryPhone,
    form.secondaryPhone,
    form.email,
    form.maritalStatus,
    form.universityEducation,
  ]

  return requiredValues.every((value) => String(value).trim() !== '')
}

async function submitForm() {
  if (!validateForm()) {
    await showErrorAlert(t('employees.form.requiredError'))
    return
  }

  emit('save', { ...form })
}
</script>

<style scoped>
.employee-form {
  display: flex;
  flex-direction: column;
  gap: 1.6rem;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1rem 1.1rem;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 0.45rem;
}

.full-width {
  grid-column: 1 / -1;
}

.form-group label {
  font-size: 0.92rem;
  font-weight: 700;
  color: var(--color-dark);
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 0.8rem;
  padding-top: 0.4rem;
  border-top: 1px solid #edf2f7;
}

@media (max-width: 768px) {
  .form-grid {
    grid-template-columns: 1fr;
  }
}
</style>