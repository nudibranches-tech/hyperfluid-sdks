# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .activity_change import ActivityChange
    from .environment_kind import EnvironmentKind
    from .event_agent import EventAgent
    from .release_ref import ReleaseRef


@dataclasses.dataclass(kw_only=True)
class ActivityEvent(BaseModel):
    """One row of the Activity."""

    actor_kind: str
    """`human`, `ai`, `forge` or `system`."""

    at: datetime

    carried: list[UUID]
    """The Changes the release carries, on a release's row: a Change's filter shows how it went
    live."""

    data: dict[str, t.Any]
    """What the kind needs to be put into words (a Change's event data as recorded)."""

    kind: str
    """A Change's event kind (`created`, `approved`, `applied`…), or one of the release's:
    `release_cut`, `release_built`, `release_failed`, `pinned`, `returned`, `checks_run`,
    `signed_off`."""

    actor_id: UUID | None = None
    """Absent when nothing recorded who."""

    agent: EventAgent | None = None

    change: ActivityChange | None = None

    environment: EnvironmentKind | None = None

    from_release: ReleaseRef | None = None

    on_behalf_of: UUID | None = None
    """The person an AI or a system step acted for."""

    release: ReleaseRef | None = None
