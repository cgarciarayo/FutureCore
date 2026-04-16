<template>
  <div class="page-card chart-card">
    <div class="chart-header">
      <h3>{{ title }}</h3>
      <span class="chart-badge">{{ datasetLabel }}</span>
    </div>

    <div v-if="!normalizedChartData.length" class="empty-message">
      No hay datos disponibles.
    </div>

    <div v-else class="chart-container">
      <Bar :data="barData" :options="chartOptions" />
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import {
  Chart as ChartJs,
  Title,
  Tooltip,
  Legend,
  BarElement,
  CategoryScale,
  LinearScale,
} from 'chart.js'
import { Bar } from 'vue-chartjs'

ChartJs.register(Title, Tooltip, Legend, BarElement, CategoryScale, LinearScale)

const props = defineProps({
  title: {
    type: String,
    required: true,
  },
  chartData: {
    type: Array,
    required: true,
  },
  datasetLabel: {
    type: String,
    default: 'Valor',
  },
  labelKey: {
    type: String,
    default: 'label',
  },
  valueKey: {
    type: String,
    default: 'value',
  },
})

const normalizedChartData = computed(() => {
  return (props.chartData || []).map((item) => ({
    label: item[props.labelKey],
    value: item[props.valueKey],
  }))
})

const barData = computed(() => {
  return {
    labels: normalizedChartData.value.map((item) => item.label),
    datasets: [
      {
        label: props.datasetLabel,
        data: normalizedChartData.value.map((item) => item.value),
        borderRadius: 10,
        maxBarThickness: 28,
        backgroundColor: '#026FC1',
        hoverBackgroundColor: '#028CF5',
      },
    ],
  }
})

const chartOptions = {
  indexAxis: 'y',
  responsive: true,
  maintainAspectRatio: false,
  layout: {
    padding: {
      top: 8,
      right: 8,
      bottom: 4,
      left: 4,
    },
  },
  plugins: {
    legend: {
      display: false,
    },
    tooltip: {
      backgroundColor: '#001021',
      titleColor: '#ffffff',
      bodyColor: '#ffffff',
      padding: 10,
      cornerRadius: 10,
    },
  },
  scales: {
    x: {
      beginAtZero: true,
      grid: {
        color: '#e9f1f7',
      },
      ticks: {
        precision: 0,
        color: '#4a6178',
        font: {
          size: 11,
        },
      },
    },
    y: {
      grid: {
        display: false,
      },
      ticks: {
        color: '#4a6178',
        font: {
          size: 11,
        },
      },
    },
  },
}
</script>

<style scoped>
.chart-card {
  border: 1px solid rgba(2, 111, 193, 0.07);
  background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
  box-shadow: 0 14px 28px rgba(0, 16, 33, 0.04);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.chart-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 18px 36px rgba(0, 16, 33, 0.07);
}

.chart-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.75rem;
  margin-bottom: 1rem;
}

.chart-card h3 {
  margin: 0;
  color: var(--color-dark);
}

.chart-badge {
  display: inline-flex;
  align-items: center;
  padding: 0.3rem 0.72rem;
  border-radius: 999px;
  background: #eef7ff;
  color: var(--color-primary);
  font-size: 0.75rem;
  font-weight: 800;
  white-space: nowrap;
}

.chart-container {
  position: relative;
  height: 330px;
}

.empty-message {
  color: var(--color-text-soft);
  line-height: 1.6;
}

@media (max-width: 700px) {
  .chart-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .chart-container {
    height: 290px;
  }
}
</style>