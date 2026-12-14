# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PlaceAppView(BaseModel):
    """An app of a place as the page shows it: what is stored, and what its live read says."""

    app_slug: str

    kind: str
    """`web`, `service` or `job`."""

    orphaned: bool
    """The app of a part the pinned release no longer has: it still runs, Yggdrasil never
    deletes it, a person removes it."""

    part: str

    active_runs: int | None = None
    """A `job` app: the runs going right now."""

    container_app_id: UUID | None = None

    endpoint: str | None = None

    last_run_at: str | None = None
    """A `job` app: when it last started a run (RFC 3339); absent before the first."""

    last_success_at: str | None = None
    """A `job` app: when a run last succeeded (RFC 3339); absent until one has."""

    schedule: str | None = None
    """A `job` app: when it runs (its cron expression, read in UTC), as read from the app."""

    status: str | None = None
    """`ready`, `starting`, `missing`, `unreadable`; absent when the app was not read. A `job`
    app is `ready` once its CronJob is in place (suspended or not), whatever its last run did."""

    suspended: bool | None = None
    """A `job` app: no run starts on its own (every Preview's job is suspended: draft code never
    runs on a schedule by itself)."""
