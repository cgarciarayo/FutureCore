import Swal from 'sweetalert2'
import i18n from '@/locales'

/**
 * Muestra un mensaje de error.
 *
 * @param {string} text texto del mensaje
 * @returns {Promise}
 */
export function showErrorAlert(text) {
  return Swal.fire({
    icon: 'error',
    title: i18n.global.t('alerts.errorTitle'),
    text,
    confirmButtonText: i18n.global.t('alerts.accept'),
  })
}

/**
 * Muestra un mensaje de exito.
 *
 * @param {string} text texto del mensaje
 * @returns {Promise}
 */
export function showSuccessAlert(text) {
  return Swal.fire({
    icon: 'success',
    title: i18n.global.t('alerts.successTitle'),
    text,
    confirmButtonText: i18n.global.t('alerts.accept'),
  })
}

/**
 * Muestra un mensaje de confirmacion.
 *
 * @param {string} title titulo del mensaje
 * @param {string} text texto del mensaje
 * @returns {Promise}
 */
export function showConfirmAlert(title, text) {
  return Swal.fire({
    icon: 'question',
    title,
    text,
    showCancelButton: true,
    confirmButtonText: i18n.global.t('alerts.accept'),
    cancelButtonText: i18n.global.t('alerts.cancel'),
  })
}

/**
 * Muestra una confirmacion para una accion de baja.
 *
 * @param {string} text texto del mensaje
 * @returns {Promise}
 */
export function showDeleteConfirmAlert(text) {
  return Swal.fire({
    icon: 'warning',
    title: i18n.global.t('alerts.deactivateTitle'),
    text,
    showCancelButton: true,
    confirmButtonText: i18n.global.t('alerts.confirmDeactivate'),
    cancelButtonText: i18n.global.t('alerts.cancel'),
    reverseButtons: true,
  })
}