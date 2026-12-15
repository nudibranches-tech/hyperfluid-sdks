# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .event_agent import EventAgent


@dataclasses.dataclass(kw_only=True)
class ChangeEventView(BaseModel):
    """One step in the activity of a Change. `kind` is the event's word (`created`, `edited`,
    `run_finished`, `built`, `submitted`, `approved`, `apply_queued`, `applied`, `released`,
    `pinned`, `signed_off`, `shipped`, `closed`…); the console puts it into words with `data`."""

    actor_kind: str
    """`human`, `ai`, `forge` or `system`."""

    at: datetime

    data: dict[str, t.Any]

    kind: str

    actor_id: UUID | None = None

    agent: EventAgent | None = None

    on_behalf_of: UUID | None = None
    """The person an AI or a system step acted for."""
