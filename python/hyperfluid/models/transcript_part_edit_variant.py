# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TranscriptPartEditVariant(BaseModel):
    """A file the Builder edited, with its unified diff."""

    diff: str

    kind: t.Literal["edit"] = "edit"

    path: str

    at: datetime | None = None

    ended_at: datetime | None = None

    subagent: str | None = None
    """The subagent session (a `task` the Builder started) the part belongs to; absent for the
    Builder's own session. Its tokens and time are the run's."""

    truncated: bool | None = None
