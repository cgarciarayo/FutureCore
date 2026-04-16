<template>
  <div class="project-form">
    <div class="form-grid">
      <div class="form-group full-width">
        <label for="description">{{ t('projects.form.description') }}</label>
        <input
          id="description"
          v-model="form.description"
          class="input-base"
          type="text"
        />
      </div>

      <div class="form-group">
        <label for="startDate">{{ t('projects.form.startDate') }}</label>
        <input id="startDate" v-model="form.startDate" class="input-base" type="date" />
      </div>

      <div class="form-group">
        <label for="endDate">{{ t('projects.form.endDate') }}</label>
        <input id="endDate" v-model="form.endDate" class="input-base" type="date" />
      </div>

      <div class="form-group full-width">
        <label for="place">{{ t('projects.form.place') }}</label>
        <input id="place" v-model="form.place" class="input-base" type="text" />
      </div>

      <div class="form-group full-width">
        <label for="observations">{{ t('projects.form.observations') }}</label>
        <textarea
          id="observations"
          v-model="form.observations"
          class="textarea-base"
          rows="4"
        />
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
  description: '',
  startDate: '',
  endDate: '',
  place: '',
  observations: '',
})

function fillForm(data) {
  form.description = data?.description || ''
  form.startDate = data?.startDate || ''
  form.endDate = data?.endDate || ''
  form.place = data?.place || ''
  form.observations = data?.observations || ''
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
    form.description,
    form.startDate,
    form.place,
    form.observations,
  ]

  return requiredValues.every((value) => String(value).trim() !== '')
}

async function submitForm() {
  if (!validateForm()) {
    await showErrorAlert(t('projects.form.requiredError'))
    return
  }

  emit('save', { ...form })
}
</script>

<style scoped>
.project-form {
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