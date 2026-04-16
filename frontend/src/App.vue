<template>
  <div class="app-shell">
    <aside class="sidebar">
      <div class="sidebar-brand">
        <img
          class="sidebar-logo"
          :src="logoWhite"
          alt="FutureSpace"
        />
        <p class="sidebar-subtitle">{{ t('app.subtitle') }}</p>
      </div>

      <nav class="sidebar-nav">
        <RouterLink class="nav-link" to="/">
          {{ t('nav.home') }}
        </RouterLink>

        <RouterLink class="nav-link" to="/employees">
          {{ t('nav.employees') }}
        </RouterLink>

        <RouterLink class="nav-link" to="/projects">
          {{ t('nav.projects') }}
        </RouterLink>

        <RouterLink class="nav-link" to="/assignments">
          {{ t('nav.assignments') }}
        </RouterLink>

        <RouterLink class="nav-link" to="/dashboard">
          {{ t('nav.dashboard') }}
        </RouterLink>
      </nav>
    </aside>

    <div class="main-layout">
      <header class="topbar">
        <div class="topbar-brand">
          <div class="topbar-logo-box">
            <img
              class="topbar-logo"
              :src="logoSymbol"
              alt="FutureSpace"
            />
          </div>

          <div class="topbar-copy">
            <p class="topbar-kicker">{{ t('app.kicker') }}</p>
            <h1 class="topbar-title">{{ t('app.title') }}</h1>
          </div>
        </div>
      </header>

      <main class="page-content">
        <RouterView />
      </main>
    </div>
  </div>
</template>

<script setup>
import { RouterLink, RouterView } from 'vue-router'
import { useI18n } from 'vue-i18n'
import logoWhite from '@/assets/branding/futurespace-logo-white.png'
import logoSymbol from '@/assets/branding/futurespace-symbol-blue.png'

const { t } = useI18n()
</script>

<style scoped>
.app-shell {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 320px 1fr;
  background: #f3f7fb;
}

.sidebar {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
  padding: 1.4rem 1rem;
  background: linear-gradient(180deg, #001021 0%, #001a32 100%);
  color: #ffffff;
  box-shadow: 8px 0 30px rgba(0, 16, 33, 0.18);
  position: sticky;
  top: 0;
  height: 100vh;
}

.sidebar-brand {
  padding: 0.35rem 0.45rem 1.25rem;
  border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}

.sidebar-logo {
  display: block;
  width: min(220px, 100%);
  height: auto;
  object-fit: contain;
}

.sidebar-subtitle {
  margin: 0.35rem 0 0;
  color: rgba(255, 255, 255, 0.82);
  font-size: 0.98rem;
  font-weight: 500;
}

.sidebar-nav {
  display: flex;
  flex-direction: column;
  gap: 0.85rem;
  padding: 0 0.2rem;
}

.nav-link {
  display: flex;
  align-items: center;
  min-height: 58px;
  padding: 0 1.15rem;
  border-radius: 18px;
  color: #ffffff;
  text-decoration: none;
  font-size: 1.02rem;
  font-weight: 700;
  transition:
    background-color 0.2s ease,
    transform 0.2s ease,
    box-shadow 0.2s ease;
}

.nav-link:hover {
  background: rgba(2, 140, 245, 0.16);
  transform: translateX(2px);
}

.nav-link.router-link-exact-active {
  background: linear-gradient(135deg, #026fc1 0%, #028cf5 100%);
  box-shadow: 0 12px 24px rgba(2, 111, 193, 0.28);
}

.main-layout {
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.topbar {
  padding: 1.05rem 2rem;
  background: rgba(255, 255, 255, 0.78);
  backdrop-filter: blur(10px);
  border-bottom: 1px solid rgba(2, 111, 193, 0.08);
  position: sticky;
  top: 0;
  z-index: 20;
}

.topbar-brand {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.topbar-logo-box {
  width: 56px;
  height: 56px;
  border-radius: 18px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, rgba(2, 111, 193, 0.1) 0%, rgba(212, 241, 255, 0.7) 100%);
  border: 1px solid rgba(2, 111, 193, 0.08);
  flex-shrink: 0;
}

.topbar-logo {
  width: 32px;
  height: 32px;
  object-fit: contain;
}

.topbar-copy {
  min-width: 0;
}

.topbar-kicker {
  margin: 0 0 0.2rem 0;
  font-size: 0.82rem;
  font-weight: 800;
  text-transform: uppercase;
  letter-spacing: 0.08em;
  color: #026fc1;
}

.topbar-title {
  margin: 0;
  font-size: 1.15rem;
  font-weight: 800;
  color: #001021;
  line-height: 1.2;
}

.page-content {
  padding: 1.4rem 2rem 2rem;
}

@media (max-width: 1100px) {
  .app-shell {
    grid-template-columns: 270px 1fr;
  }

  .topbar {
    padding: 1rem 1.35rem;
  }

  .page-content {
    padding: 1.2rem 1.35rem 1.6rem;
  }
}

@media (max-width: 900px) {
  .app-shell {
    grid-template-columns: 1fr;
  }

  .sidebar {
    position: relative;
    height: auto;
    padding-bottom: 1rem;
  }

  .main-layout {
    width: 100%;
  }

  .topbar {
    position: relative;
  }
}

@media (max-width: 700px) {
  .topbar-brand {
    align-items: flex-start;
  }

  .topbar-title {
    font-size: 1rem;
  }

  .page-content {
    padding: 1rem;
  }
}
</style>