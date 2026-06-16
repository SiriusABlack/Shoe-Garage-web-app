/* ════════════════════════════════════════
   main.js — Garage Frontend
   ════════════════════════════════════════ */

'use strict';

/* ── Mobile menu ── */
function toggleMobileMenu() {
  const menu = document.getElementById('mobileMenu');
  if (menu) menu.classList.toggle('open');
}

/* ── Password visibility toggle ── */
function togglePassword(inputId) {
  const input = document.getElementById(inputId);
  const eye   = document.getElementById(inputId + '-eye');
  if (!input) return;
  if (input.type === 'password') {
    input.type = 'text';
    if (eye) eye.textContent = '◎';
  } else {
    input.type = 'password';
    if (eye) eye.textContent = '◉';
  }
}

/* ── Auto-dismiss alerts after 5s ── */
function initAlerts() {
  document.querySelectorAll('.alert').forEach(alert => {
    setTimeout(() => {
      alert.style.transition = 'opacity 0.4s ease, transform 0.4s ease';
      alert.style.opacity = '0';
      alert.style.transform = 'translateY(-4px)';
      setTimeout(() => alert.remove(), 400);
    }, 5000);
  });
}

/* ── Stagger card animations ── */
function initStaggerAnimations() {
  const cards = document.querySelectorAll('.item-card, .stat-card');
  cards.forEach((card, i) => {
    card.style.animationDelay = `${i * 60}ms`;
  });
  const rows = document.querySelectorAll('.table-row-anim');
  rows.forEach((row, i) => {
    row.style.animationDelay = `${i * 40}ms`;
  });
}

/* ── Active nav link ── */
function initActiveNav() {
  const path = window.location.pathname;
  document.querySelectorAll('.nav-links a').forEach(link => {
    const href = link.getAttribute('href');
    if (href && path.startsWith(href) && href !== '/') {
      link.classList.add('active');
    }
  });
}

/* ── Delete confirmation (extra safety) ── */
function confirmDelete(itemName) {
  return confirm(`Are you sure you want to delete "${itemName}"?\n\nThis action cannot be undone.`);
}

/* ── Init on DOM ready ── */
document.addEventListener('DOMContentLoaded', () => {
  initAlerts();
  initStaggerAnimations();
  initActiveNav();
});
