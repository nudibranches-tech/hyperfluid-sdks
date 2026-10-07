# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AiAgentBudgetsDto(BaseModel):
    """What the agent may spend answering one question. Both unset means the
    runtime derives them from the serving's advertised context window."""

    max_completion_tokens: int | None | Unset = UNSET
    """Completion tokens per turn."""

    max_turns: int | None | Unset = UNSET
    """Tool-call round-trips per question (runtime default 10)."""
