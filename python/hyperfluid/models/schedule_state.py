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
    columns that are only ever meaningful together. Absent on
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
    """Cron expression: 5 fields with ranges, steps, lists and `JAN`/`MON` names, or a
    `@daily`/`@every 1h` shorthand, the same grammar as Pipelines."""

    suspended: bool
    """While `true`, the poller's `claim_due` never claims this row, even
    past its stored `next_run_at` — a schedule can be paused without
    losing its cron or its run history."""

    last_error: str | None = None
    """Why the last run failed. Absent for every reader except the query's owner: engine errors
    name catalogs, schemas, tables and columns."""

    last_run_at: datetime | None = None

    last_status: ScheduledRunStatus | None = None

    last_success_at: datetime | None = None
    """When this schedule last completed successfully, distinct from
    `last_run_at` (which updates on every attempt, success or failure).
    Absent if it has never succeeded. Measures staleness in wall-clock
    time — `consecutive_failures` alone can't tell a 5-minute schedule
    apart from a daily one that's failed the same number of times."""

    next_run_at: datetime | None = None
    """When the next run is due."""

    service_account_id: UUID | None = None
    """The service account this schedule runs as. The query runs with the rights of this account,
    not with those of `created_by`."""
