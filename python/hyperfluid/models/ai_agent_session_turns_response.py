# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_session_turn import AiAgentSessionTurn


@dataclasses.dataclass(kw_only=True)
class AiAgentSessionTurnsResponse(BaseModel):
    """The `AiAgentSessionTurnsResponse` object."""

    turns: list[AiAgentSessionTurn]
