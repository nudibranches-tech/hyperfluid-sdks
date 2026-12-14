# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .cron_concurrency_policy import CronConcurrencyPolicy


@dataclasses.dataclass(kw_only=True)
class CronJobResponse(BaseModel):
    """The schedule of a CronJob app, as declared, with what the CronJob reports.
    An absent tunable means the platform default applies."""

    schedule: str

    active_deadline_seconds: int | None = None

    active_jobs: int | None = None
    """Runs going right now. Absent until the operator has read the CronJob."""

    backoff_limit: int | None = None

    concurrency_policy: CronConcurrencyPolicy | None = None

    last_schedule_time: str | None = None
    """RFC 3339 time the CronJob last started a run. Absent before the first run."""

    last_successful_time: str | None = None
    """RFC 3339 time a run last completed successfully. Absent until one has."""

    suspend: bool | None = None

    time_zone: str | None = None
