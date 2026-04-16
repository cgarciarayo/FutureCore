<template>
  <div class="modal-overlay" @click.self="$emit('close')">
    <div class="modal-container">
      <div class="modal-header">
        <div class="modal-header-text">
          <p class="modal-kicker">{{ t('modal.kicker') }}</p>
          <h3>{{ title }}</h3>
        </div>

        <button class="close-button" type="button" @click="$emit('close')">
          ✕
        </button>
      </div>

      <div class="modal-body">
        <slot />
      </div>
    </div>
  </div>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

defineProps({
  title: {
    type: String,
    required: true,
  },
})

defineEmits(['close'])

const { t } = useI18n()
</script>

<style scoped>
.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 16, 33, 0.42);
  backdrop-filter: blur(5px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 1.2rem;
  z-index: 1000;
}

.modal-container {
  width: 100%;
  max-width: 960px;
  background: var(--color-white);
  border: 1px solid var(--color-border);
  border-radius: 22px;
  box-shadow: 0 24px 60px rgba(0, 16, 33, 0.2);
  overflow: hidden;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 1rem;
  padding: 1.25rem 1.4rem;
  border-bottom: 1px solid #edf2f7;
  background: linear-gradient(180deg, #ffffff 0%, #f9fbfe 100%);
}

.modal-header-text h3 {
  margin: 0.2rem 0 0;
  font-size: 1.45rem;
  font-weight: 800;
  color: var(--color-dark);
}

.modal-kicker {
  margin: 0;
  font-size: 0.82rem;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.05em;
  color: var(--color-primary);
}

.close-button {
  border: none;
  background: #eef4fa;
  color: var(--color-dark);
  width: 42px;
  height: 42px;
  border-radius: 12px;
  font-size: 1rem;
  cursor: pointer;
  transition: 0.15s ease;
}

.close-button:hover {
  background: #dde8f3;
}

.modal-body {
  padding: 1.4rem;
}
</style>