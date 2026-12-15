# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .cron_concurrency_policy import (
        CronConcurrencyPolicy,
        CronConcurrencyPolicyLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class CronJobInput(BaseModel):
    """Runs the app's container to completion on a schedule, instead of serving
    traffic. Setting it makes the app a CronJob: it must listen on no port, not
    be exposed to the internet, and have neither autoscaling, custom domains, a
    health check nor metrics.

    Every field but `schedule` is optional and, when left out, takes the platform
    default at reconcile time (`Forbid`, 1 retry, no deadline, not suspended)."""

    schedule: str
    """Cron expression with five fields (minute hour day-of-month month
    day-of-week, numeric or `MON`/`JAN` names), or `@hourly`, `@daily`,
    `@weekly`, `@monthly`, `@yearly`, `@every <duration>`. Read in
    `time_zone`, UTC when that is absent."""

    active_deadline_seconds: int | None | Unset = UNSET
    """Seconds a run may last before it is stopped and counts as failed."""

    backoff_limit: int | None | Unset = UNSET
    """Times a failed run is retried before it counts as failed (at most 100)."""

    concurrency_policy: (
        CronConcurrencyPolicy | CronConcurrencyPolicyLiteral | None | Unset
    ) = UNSET

    suspend: bool | None | Unset = UNSET
    """When true no new run starts; a run already going finishes. The app being
    stopped (`enabled: false`) suspends it too."""

    time_zone: str | None | Unset = UNSET
    """IANA time zone the schedule is read in (e.g. `Europe/Paris`)."""


class _CronJobInputParamRequired(t.TypedDict):
    schedule: str
    """Cron expression with five fields (minute hour day-of-month month
    day-of-week, numeric or `MON`/`JAN` names), or `@hourly`, `@daily`,
    `@weekly`, `@monthly`, `@yearly`, `@every <duration>`. Read in
    `time_zone`, UTC when that is absent."""


class CronJobInputParam(_CronJobInputParamRequired, total=False):
    """The JSON of :class:`CronJobInput` as a dict, keyed by its JSON names: methods take either."""

    active_deadline_seconds: int | None
    """Seconds a run may last before it is stopped and counts as failed."""

    backoff_limit: int | None
    """Times a failed run is retried before it counts as failed (at most 100)."""

    concurrency_policy: CronConcurrencyPolicy | CronConcurrencyPolicyLiteral | None

    suspend: bool | None
    """When true no new run starts; a run already going finishes. The app being
    stopped (`enabled: false`) suspends it too."""

    time_zone: str | None
    """IANA time zone the schedule is read in (e.g. `Europe/Paris`)."""
