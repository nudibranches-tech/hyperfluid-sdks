# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .masked_count import MaskedCount
    from .tool_error_code import ToolErrorCode


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventStepFinishedVariant(BaseModel):
    """The `LogInvestigationEventStepFinishedVariant` object."""

    kind: t.Literal["step_finished"] = "step_finished"

    masked: MaskedCount

    ok: bool

    step: int

    summary: str
    """Written by the tool, for example `1,284 matches on 4 of 6 pods`."""

    error_code: ToolErrorCode | None = None
