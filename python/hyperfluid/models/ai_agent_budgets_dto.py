# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentBudgetsDto(BaseModel):
    """What the agent may spend answering one question. Both unset means the
    runtime derives them from the serving's advertised context window."""

    max_completion_tokens: int | None = None
    """Completion tokens per turn."""

    max_turns: int | None = None
    """Tool-call round-trips per question (runtime default 10)."""


class AiAgentBudgetsDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`AiAgentBudgetsDto` as a dict, keyed by its JSON names: methods take either."""

    max_completion_tokens: int | None
    """Completion tokens per turn."""

    max_turns: int | None
    """Tool-call round-trips per question (runtime default 10)."""
