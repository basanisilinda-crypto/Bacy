# System Health & Recovery — Design

## Intent
Add one **System Health & Recovery** page to the existing Loop Secure administrator workspace. The page gives the owner a truthful view of the website/API connection, safe storage-maintenance findings, existing activity, and the setup status of SMS and backups without changing customer/payment/device workflows.

## Goals
- Preserve the current dashboard layout, navigation style, fonts, and existing views.
- Show website availability and the last successful authenticated overview refresh as separate facts.
- Offer the existing storage-maintenance endpoint only in dry-run mode, reporting candidate count and reclaimable installer bytes.
- Surface recent existing audit events.
- Clearly label SMS and automated backups as not configured unless a verified integration exists.
- Keep automatic code repair disabled; provide safe diagnostics and clear recovery boundaries.

## Non-goals and anti-goals
- No production deployment, Supabase migration, database mutation, customer/payment/device record changes, or secret changes.
- No SMS sending, backup creation/restoration, or automatic code rewriting in this increment.
- No use of the public `/health` response as proof of database health; it currently reports Worker configuration only.
- No destructive storage cleanup from the dashboard. The only storage action is `POST /api/admin/maintenance` with `dry_run: true`.

## Constraints and current-state findings
- The repository is `basanisilinda-crypto/Bacy`; work is isolated to a feature branch in that original repository.
- The existing Cloudflare Worker source in GitHub is older than the deployed Worker/runtime. The deployed website must not be overwritten from this baseline until the drift is reconciled.
- The runtime reference for `loop-manager-v39` includes a storage-maintenance dry-run endpoint with fail-closed installer retention rules.
- No verified SMS gateway or automated database backup/restore integration was found in the inspected source/runtime.
- Existing audit events and overview refresh already exist and can be reused without adding database tables.

## Approaches considered
1. **Extend the existing static dashboard source and regenerate the Worker assets (selected).** Keeps one page in the current layout and uses the existing build pipeline. Changes remain on a branch until the live Worker drift is reconciled.
2. Add a Worker-only page. Rejected because it would duplicate the dashboard UI and create a second source of truth.
3. Add new Supabase tables/functions for SMS, backups, and automated repair now. Deferred because the live backend is newer than the repository baseline and these integrations require provider/backup decisions and separate acceptance checks.

## Behaviour
- Website status means the page is loaded.
- API/database status is derived only from the last successful authenticated overview fetch; it is not inferred from the Worker's configuration-only `/health` response.
- Storage scan runs only the existing dry-run maintenance operation and displays its returned values. No delete/cleanup call is exposed.
- SMS and backup cards show “Not configured” with the missing prerequisite explained.
- Recovery is diagnostic-only. Any repair requiring code, schema, or production changes remains disabled until a reviewed patch, verified backup, and rollback plan exist.
- Activity shows a small selection of the existing audit events; the full Activity log remains unchanged.

## Acceptance
- One additional navigation item and one page; all existing views remain intact.
- Page is usable on mobile and desktop and retains the current visual system.
- Storage scan sends exactly `{dry_run: true}` to the existing maintenance route.
- Tests cover navigation, truthful integration states, and the dry-run-only guard.
- Cloudflare Worker tests and dry-run build pass in CI.
- No merge to `main` and no live deployment in this change.
