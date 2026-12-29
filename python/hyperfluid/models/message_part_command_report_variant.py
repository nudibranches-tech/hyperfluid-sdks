# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartCommandReportVariant(BaseModel):
    """How a background command ended."""

    command: str

    command_id: str
    """The `command_id` of the call that started it."""

    kind: t.Literal["command_report"] = "command_report"

    output: str
    """What it printed, truncated like a tool's output."""

    status: str
    """completed | error | cancelled"""

    duration_ms: int | None = None
    """How long it ran, in milliseconds."""

    exit_code: int | None = None
    """Its exit code; absent when it did not end by itself."""

    id: str | None = None
    """Id of the engine's message."""
