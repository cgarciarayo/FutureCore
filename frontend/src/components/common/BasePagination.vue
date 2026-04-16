<template>
  <div class="pagination-wrapper">
    <div class="pagination-info">
      <span>{{ t('common.page') }} {{ page + 1 }} {{ t('common.of') }} {{ totalPages || 1 }}</span>
      <span>·</span>
      <span>{{ totalElements }} {{ t('common.results') }}</span>
    </div>

    <div class="pagination-actions">
      <label class="size-label">
        <span>{{ t('common.show') }}</span>
        <select :value="size" class="select-base size-select" @change="handleSizeChange">
          <option :value="5">5</option>
          <option :value="10">10</option>
          <option :value="15">15</option>
        </select>
      </label>

      <button
        class="secondary-btn"
        type="button"
        :disabled="first"
        @click="$emit('change-page', page - 1)"
      >
        {{ t('common.previous') }}
      </button>

      <button
        class="primary-btn"
        type="button"
        :disabled="last"
        @click="$emit('change-page', page + 1)"
      >
        {{ t('common.next') }}
      </button>
    </div>
  </div>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

defineProps({
  page: {
    type: Number,
    required: true,
  },
  size: {
    type: Number,
    required: true,
  },
  totalPages: {
    type: Number,
    required: true,
  },
  totalElements: {
    type: Number,
    required: true,
  },
  first: {
    type: Boolean,
    required: true,
  },
  last: {
    type: Boolean,
    required: true,
  },
})

const emit = defineEmits(['change-page', 'change-size'])
const { t } = useI18n()

function handleSizeChange(event) {
  emit('change-size', Number(event.target.value))
}
</script>

<style scoped>
.pagination-wrapper {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
  flex-wrap: wrap;
  background-color: var(--color-white);
  border: 1px solid var(--color-border);
  border-radius: var(--radius-md);
  padding: 1rem 1.2rem;
  box-shadow: var(--shadow-soft);
}

.pagination-info {
  display: flex;
  gap: 0.5rem;
  flex-wrap: wrap;
  color: var(--color-text-soft);
  font-weight: 600;
}

.pagination-actions {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  flex-wrap: wrap;
}

.size-label {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  color: var(--color-text-soft);
  font-weight: 600;
}

.size-select {
  width: auto;
  min-width: 84px;
}

button:disabled {
  opacity: 0.55;
  cursor: not-allowed;
  transform: none;
}
</style>