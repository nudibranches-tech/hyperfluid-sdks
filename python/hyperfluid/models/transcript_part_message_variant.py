# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .transcript_role import TranscriptRole


@dataclasses.dataclass(kw_only=True)
class TranscriptPartMessageVariant(BaseModel):
    """A message: the prompt, or the Builder's words (markdown)."""

    kind: t.Literal["message"] = "message"

    role: TranscriptRole

    text: str

    at: datetime | None = None
    """When the part began."""

    ended_at: datetime | None = None
    """When it ended, when the Builder's session says."""

    subagent: str | None = None
    """The subagent session (a `task` the Builder started) the part belongs to; absent for the
    Builder's own session. Its tokens and time are the run's."""

    truncated: bool | None = None
