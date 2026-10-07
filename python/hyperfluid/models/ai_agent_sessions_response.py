# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_session_summary import AiAgentSessionSummary


@dataclasses.dataclass(kw_only=True)
class AiAgentSessionsResponse(BaseModel):
    """The `AiAgentSessionsResponse` object."""

    sessions: list[AiAgentSessionSummary]
