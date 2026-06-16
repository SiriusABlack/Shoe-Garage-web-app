/* ════════════════════════════════════════
   password-strength.js
   ════════════════════════════════════════ */

'use strict';

document.addEventListener('DOMContentLoaded', () => {
  const input  = document.getElementById('regPassword');
  const fill   = document.getElementById('strengthFill');
  const label  = document.getElementById('strengthLabel');
  if (!input || !fill) return;

  const levels = [
    { min: 0,  pct: '0%',   color: 'transparent', text: '' },
    { min: 1,  pct: '25%',  color: '#f87171',     text: 'Weak' },
    { min: 2,  pct: '50%',  color: '#fbbf24',     text: 'Fair' },
    { min: 3,  pct: '75%',  color: '#60a5fa',     text: 'Good' },
    { min: 4,  pct: '100%', color: '#c8f564',     text: 'Strong' },
  ];

  function score(pwd) {
    let s = 0;
    if (pwd.length >= 8)  s++;
    if (pwd.length >= 12) s++;
    if (/[A-Z]/.test(pwd) && /[a-z]/.test(pwd)) s++;
    if (/[0-9]/.test(pwd)) s++;
    if (/[^A-Za-z0-9]/.test(pwd)) s++;
    return Math.min(s, 4);
  }

  input.addEventListener('input', () => {
    const s = input.value.length === 0 ? 0 : score(input.value);
    const lvl = levels[s];
    fill.style.width = lvl.pct;
    fill.style.background = lvl.color;
    if (label) label.textContent = lvl.text;
  });
});
