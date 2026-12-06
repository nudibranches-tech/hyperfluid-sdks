# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tool_name import ToolName


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventStepStartedVariant(BaseModel):
    """The `LogInvestigationEventStepStartedVariant` object."""

    call: str
    """Rendered by the server from the typed arguments, for example
    `search_logs("timed out", 1h)`."""

    kind: t.Literal["step_started"] = "step_started"

    purpose: str
    """Model-written, at most 120 characters, plain text."""

    step: int

    tool: ToolName

    turn: int
