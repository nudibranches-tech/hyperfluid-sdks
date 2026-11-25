# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_activity_event_response import RedTeamActivityEventResponse


@dataclasses.dataclass(kw_only=True)
class RedTeamRunActivityResponse(BaseModel):
    """What a running audit's agents did lately, newest last."""

    agents: int
    """Agents seen so far, the coordinator included."""

    events: list[RedTeamActivityEventResponse]

    files_read: int
    """Distinct files read so far."""
