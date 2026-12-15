# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .normalized_message import NormalizedMessage
    from .transcript_part import TranscriptPart
    from .transcript_shape import TranscriptShape


@dataclasses.dataclass(kw_only=True)
class RunTranscriptView(BaseModel):
    """`GET …/runs/{id}/transcript`: the snapshot of the Builder's Code session, taken when the run
    ended. It is rendered with the Code session pane's snapshot view."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    bytes_: int

    complete: bool
    """Kept at the run's end. Always true for a `code` snapshot, which is only taken then."""

    messages: list[NormalizedMessage]
    """Code's normalized messages of the conversation and its sub-agents' (`session_id` tells
    them apart), oldest first. Empty for a `parts` transcript."""

    parts: list[TranscriptPart]
    """The Builder's own parts, for a transcript kept before it ran in Code. Empty otherwise."""

    run_id: UUID

    shape: TranscriptShape

    kept_at: datetime | None = None
    """When it was kept; absent while nothing was kept yet."""

    note: str | None = None
    """Why the transcript is empty ("the session could not be read") or cut."""
