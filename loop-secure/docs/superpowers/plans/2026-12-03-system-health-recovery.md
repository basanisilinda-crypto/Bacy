# System Health & Recovery — Implementation Plan

## Task 1 — Add acceptance tests first
- Add `cloudflare-admin/test/system-health-ui.test.js`.
- Assert the generated HTML contains the System Health & Recovery navigation item and page section.
- Assert SMS, backup, and automatic repair are truthfully labelled as not configured/disabled.
- Assert the UI invokes the maintenance endpoint with `dry_run: true` and does not expose a destructive maintenance call.
- Expand the existing test script to run every `test/*.test.js` file.

## Task 2 — Add the page to the existing interface
- Add one `data-view="system-health"` navigation button in `backend/static/index.html`.
- Add one `system-health-view` section alongside the existing overview, customers, payments, messages, support, and activity sections.
- Include separate status, storage scan, SMS, backup, recovery, and recent-activity areas. Keep existing customer/payment/device sections untouched.

## Task 3 — Wire the page using existing contracts
- Extend `showView` with the new view and its heading copy.
- Add `renderSystemHealth` using the authenticated account, last successful overview refresh, and existing `state.audit` data.
- Add `runStorageScan` using only `api('/admin/maintenance', { method: 'POST', body: JSON.stringify({ dry_run: true }) })`.
- Do not add a new database route, migration, SMS provider, backup provider, or automatic repair operation.
- Refresh the generated Cloudflare assets using the repository's existing generator.

## Task 4 — Add responsive styling
- Append narrowly scoped styles for the new page, status rows, cards, and scan result.
- Reuse existing CSS variables, typography, spacing, and breakpoints. Do not restyle existing screens.

## Task 5 — Run automated checks
- Add a branch-scoped GitHub Actions workflow for Cloudflare admin tests and dry-run build only; it must never deploy.
- Run `npm ci`, `npm test`, and `npm run build` in `loop-secure/cloudflare-admin`.
- Inspect the branch diff and verify only the intended source, generated asset, test, workflow, and documentation files changed.

## Task 6 — Handoff safely
- Keep the feature branch separate from `main`.
- Do not deploy the stale repository Worker source to production. Reconcile the deployed Worker/runtime drift first.
- Report CI evidence and clearly list SMS, backup, and automatic repair as pending provider/production work.
