<template>
  <section class="home-view">
    <div class="hero-card">
      <div class="hero-content">
        <p class="hero-label">{{ t('home.heroLabel') }}</p>
        <h2 class="hero-title">{{ t('home.heroTitle') }}</h2>
        <p class="hero-text">
          {{ t('home.heroText') }}
        </p>
      </div>
    </div>

    <div class="modules-grid">
      <RouterLink
        class="module-card"
        :style="{ backgroundImage: buildCardBackground(employeesImage) }"
        to="/employees"
      >
        <div class="module-overlay"></div>
        <div class="module-content">
          <span class="module-tag">{{ t('home.employeesTag') }}</span>
          <h3>{{ t('home.employeesTitle') }}</h3>
          <p>{{ t('home.employeesText') }}</p>
          <span class="module-cta">{{ t('common.access', { module: t('home.employeesTitle') }) }}</span>
        </div>
      </RouterLink>

      <RouterLink
        class="module-card"
        :style="{ backgroundImage: buildCardBackground(projectsImage) }"
        to="/projects"
      >
        <div class="module-overlay"></div>
        <div class="module-content">
          <span class="module-tag">{{ t('home.projectsTag') }}</span>
          <h3>{{ t('home.projectsTitle') }}</h3>
          <p>{{ t('home.projectsText') }}</p>
          <span class="module-cta">{{ t('common.access', { module: t('home.projectsTitle') }) }}</span>
        </div>
      </RouterLink>

      <RouterLink
        class="module-card"
        :style="{ backgroundImage: buildCardBackground(assignmentsImage) }"
        to="/assignments"
      >
        <div class="module-overlay"></div>
        <div class="module-content">
          <span class="module-tag">{{ t('home.assignmentsTag') }}</span>
          <h3>{{ t('home.assignmentsTitle') }}</h3>
          <p>{{ t('home.assignmentsText') }}</p>
          <span class="module-cta">{{ t('common.access', { module: t('home.assignmentsTitle') }) }}</span>
        </div>
      </RouterLink>

      <RouterLink
        class="module-card"
        :style="{ backgroundImage: buildCardBackground(analysisImage) }"
        to="/dashboard"
      >
        <div class="module-overlay"></div>
        <div class="module-content">
          <span class="module-tag">{{ t('home.analysisTag') }}</span>
          <h3>{{ t('home.analysisTitle') }}</h3>
          <p>{{ t('home.analysisText') }}</p>
          <span class="module-cta">{{ t('common.access', { module: t('home.analysisTitle') }) }}</span>
        </div>
      </RouterLink>
    </div>
  </section>
</template>

<script setup>
import { useI18n } from 'vue-i18n'
import employeesImage from '@/assets/home/employees.jpg'
import projectsImage from '@/assets/home/projects.jpg'
import assignmentsImage from '@/assets/home/assignments.jpg'
import analysisImage from '@/assets/home/analysis.jpg'

const { t } = useI18n()

function buildCardBackground(imageUrl) {
  return `
    linear-gradient(
      180deg,
      rgba(255, 255, 255, 0.08) 0%,
      rgba(255, 255, 255, 0.18) 22%,
      rgba(255, 255, 255, 0.93) 100%
    ),
    linear-gradient(
      135deg,
      rgba(2, 111, 193, 0.12) 0%,
      rgba(212, 241, 255, 0.18) 100%
    ),
    url(${imageUrl})
  `
}
</script>

<style scoped>
.home-view {
  display: flex;
  flex-direction: column;
  gap: 1.4rem;
}

.hero-card {
  position: relative;
  overflow: hidden;
  padding: 2.25rem 2rem;
  border-radius: 28px;
  border: 1px solid rgba(2, 111, 193, 0.08);
  background:
    radial-gradient(circle at top left, rgba(2, 140, 245, 0.16) 0%, transparent 28%),
    radial-gradient(circle at bottom right, rgba(212, 241, 255, 0.8) 0%, transparent 32%),
    linear-gradient(135deg, #ffffff 0%, #eef7ff 45%, #f8fbff 100%);
  box-shadow: 0 20px 42px rgba(0, 16, 33, 0.06);
}

.hero-card::before {
  content: '';
  position: absolute;
  width: 260px;
  height: 260px;
  top: -80px;
  right: -60px;
  border-radius: 50%;
  background: rgba(2, 111, 193, 0.08);
}

.hero-card::after {
  content: '';
  position: absolute;
  width: 180px;
  height: 180px;
  bottom: -70px;
  left: -30px;
  border-radius: 50%;
  background: rgba(2, 140, 245, 0.08);
}

.hero-content {
  position: relative;
  z-index: 1;
  max-width: 860px;
  margin: 0 auto;
  text-align: center;
}

.hero-label {
  margin: 0 0 0.45rem 0;
  font-size: 0.82rem;
  font-weight: 800;
  text-transform: uppercase;
  letter-spacing: 0.08em;
  color: var(--color-primary);
}

.hero-title {
  margin: 0;
  font-size: 2.9rem;
  font-weight: 800;
  color: var(--color-dark);
  line-height: 1.1;
}

.hero-text {
  margin: 1rem auto 0;
  max-width: 720px;
  line-height: 1.8;
  color: var(--color-text-soft);
  font-size: 1.05rem;
}

.modules-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1.1rem;
}

.module-card {
  position: relative;
  overflow: hidden;
  min-height: 300px;
  padding: 1.8rem;
  border-radius: 26px;
  text-decoration: none;
  border: 1px solid rgba(2, 111, 193, 0.08);
  box-shadow: 0 18px 34px rgba(0, 16, 33, 0.05);
  transition:
    transform 0.22s ease,
    box-shadow 0.22s ease,
    border-color 0.22s ease;
  display: flex;
  align-items: flex-end;
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
}

.module-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 24px 44px rgba(0, 16, 33, 0.1);
  border-color: rgba(2, 111, 193, 0.18);
}

.module-overlay {
  position: absolute;
  inset: 0;
  background:
    linear-gradient(
      180deg,
      rgba(255, 255, 255, 0.02) 0%,
      rgba(255, 255, 255, 0.08) 22%,
      rgba(255, 255, 255, 0.94) 100%
    );
  z-index: 1;
}

.module-content {
  position: relative;
  z-index: 2;
  max-width: 78%;
  display: flex;
  flex-direction: column;
  gap: 0.7rem;
}

.module-tag {
  display: inline-flex;
  align-items: center;
  align-self: flex-start;
  padding: 0.34rem 0.8rem;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.88);
  color: var(--color-primary);
  font-size: 0.76rem;
  font-weight: 800;
  text-transform: uppercase;
  letter-spacing: 0.04em;
  backdrop-filter: blur(6px);
  box-shadow: 0 8px 18px rgba(0, 16, 33, 0.05);
}

.module-card h3 {
  margin: 0;
  font-size: 2rem;
  font-weight: 800;
  color: var(--color-dark);
  line-height: 1.1;
}

.module-card p {
  margin: 0;
  color: #40596f;
  line-height: 1.7;
  font-size: 1rem;
}

.module-cta {
  display: inline-flex;
  align-items: center;
  gap: 0.35rem;
  margin-top: 0.25rem;
  font-size: 0.92rem;
  font-weight: 800;
  color: var(--color-primary);
}

.module-cta::after {
  content: '→';
  font-size: 1rem;
}

@media (max-width: 1100px) {
  .module-content {
    max-width: 100%;
  }
}

@media (max-width: 900px) {
  .hero-card {
    padding: 1.9rem 1.5rem;
  }

  .hero-title {
    font-size: 2.25rem;
  }

  .modules-grid {
    grid-template-columns: 1fr;
  }

  .module-card {
    min-height: 250px;
  }
}

@media (max-width: 600px) {
  .hero-title {
    font-size: 1.95rem;
  }

  .hero-text {
    font-size: 0.98rem;
  }

  .module-card {
    min-height: 225px;
    padding: 1.4rem;
  }

  .module-card h3 {
    font-size: 1.7rem;
  }
}
</style>