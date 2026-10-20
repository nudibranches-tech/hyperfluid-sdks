# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scheduled_run_status import ScheduledRunStatus


@dataclasses.dataclass(kw_only=True)
class ScheduleState(BaseModel):
    """A saved query's cron schedule and everything about its scheduled
    execution — grouped into one type so "does this query have a schedule"
    and "what's its run state" can't drift apart into independently optional
    columns that are only ever meaningful together. `None` on
    `SavedQuery.schedule` means on-demand execution only; every field here is
    otherwise only ever read once that's `Some`."""

    alert_on_failure: bool
    """Whether the query has its default "keeps failing" alert rule. The
    rule itself lives on the Alerting page, where it can be tuned."""

    consecutive_failures: int
    """Consecutive scheduled-run failures, reset to 0 on a successful run.
    Lets the UI distinguish a single blip from a schedule that's been
    failing repeatedly."""

    cron: str
    """Cron expression in the platform's shared dialect — the same grammar
    Pipelines accept (5 fields with ranges/steps/lists and `JAN`/`MON`
    names, or a `@daily`/`@every 1h` shorthand), validated by
    `hf_lib_domain_pipeline::models::validate_schedule`.

    Always evaluated in **UTC**, like every other cron on the platform
    (Pipeline CronJobs, Iceberg optimize, CNPG scheduled backups). There is
    deliberately no per-query timezone: adding one is a product decision
    that has to cover DST for all of them at once, not just this surface."""

    suspended: bool
    """While `true`, the poller's `claim_due` never claims this row, even
    past its stored `next_run_at` — a schedule can be paused without
    losing its cron or its run history."""

    last_error: str | None = None
    """Why the last run failed. **Redacted to `None` for every reader except
    the query's owner** (see `SavedQuery::redact_for`): engine errors
    name catalogs, schemas, tables and columns, and any org member can read
    any saved query today, so a raw passthrough would route Trino's error
    text around the dock's OPA column policy."""

    last_run_at: datetime | None = None

    last_status: ScheduledRunStatus | None = None

    last_success_at: datetime | None = None
    """When this schedule last completed successfully, distinct from
    `last_run_at` (which updates on every attempt, success or failure).
    `None` if it has never succeeded. Measures staleness in wall-clock
    time — `consecutive_failures` alone can't tell a 5-minute schedule
    apart from a daily one that's failed the same number of times."""

    next_run_at: datetime | None = None
    """When the next run is due.

    `None` means "due at the next poll" — the scheduler's claim predicate is
    `(next_run_at IS NULL OR next_run_at <= now())`, so a freshly created or
    freshly re-scheduled query runs on the next tick rather than waiting for
    something to compute an occurrence first. It stays `None` until the
    first run: `scheduled_query_runner_job` is the only writer, advancing it
    via `next_occurrence` after each attempt. A UI must therefore read
    `None` as "imminent", never as "not scheduled"."""

    service_account_id: UUID | None = None
    """The service account this schedule runs as. Its token is what reaches
    Trino, so this — not the query's `created_by` — is the identity OPA
    authorizes the run against (see ADR-0041).

    `None` only ever describes a schedule that cannot currently run: a
    pre-ADR-0041 row suspended by the migration and still awaiting an
    assignment, or one whose account was removed. The DB mirrors exactly
    that (`saved_queries_active_schedule_needs_service_account`), and
    `claim_due` skips such rows, so an active schedule always has one."""
