/* ════════════════════════════════════════
   inventory.js — Inventory Page Logic
   ════════════════════════════════════════ */

'use strict';

/* ── Grid / List view toggle ── */
function setView(mode) {
  const container = document.getElementById('inventoryContainer');
  const gridBtn   = document.getElementById('gridViewBtn');
  const listBtn   = document.getElementById('listViewBtn');
  if (!container) return;

  if (mode === 'list') {
    container.classList.add('list-view');
    listBtn.classList.add('active');
    gridBtn.classList.remove('active');
    localStorage.setItem('garage-view', 'list');
  } else {
    container.classList.remove('list-view');
    gridBtn.classList.add('active');
    listBtn.classList.remove('active');
    localStorage.setItem('garage-view', 'grid');
  }
}

/* ── Restore saved view preference ── */
function restoreView() {
  const saved = localStorage.getItem('garage-view');
  if (saved === 'list') setView('list');
}

/* ── Debounced live search ── */
function initLiveSearch() {
  const searchInput = document.querySelector('.search-input');
  if (!searchInput) return;

  let timeout;
  searchInput.addEventListener('input', () => {
    clearTimeout(timeout);
    timeout = setTimeout(() => {
      const form = searchInput.closest('form');
      if (form) form.submit();
    }, 600);
  });
}

document.addEventListener('DOMContentLoaded', () => {
  restoreView();
  initLiveSearch();
});
