# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TranscriptPartCommandVariant(BaseModel):
    """A tool call: a command, a read, a search… with its input and its output."""

    input: dict[str, t.Any]

    kind: t.Literal["command"] = "command"

    output: str

    status: str
    """`pending`, `running`, `completed`, `error` or `refused` (the call was refused permission)."""

    title: str
    """The line opencode shows for it ("Read README.md")."""

    tool: str
    """`bash`, `read`, `grep`…"""

    at: datetime | None = None
    """When the call began and ended: the step's duration. Absent for a transcript kept before
    the parts carried their time, and the end while the call runs."""

    ended_at: datetime | None = None

    subagent: str | None = None
    """The subagent session (a `task` the Builder started) the part belongs to; absent for the
    Builder's own session. Its tokens and time are the run's."""

    truncated: bool | None = None
