# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .transcript_part import TranscriptPart


@dataclasses.dataclass(kw_only=True)
class RunTranscriptView(BaseModel):
    """`GET …/runs/{id}/transcript`."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    bytes_: int

    complete: bool
    """Kept at the run's end. A transcript kept while the run worked may lack its last minute."""

    parts: list[TranscriptPart]

    run_id: UUID

    kept_at: datetime | None = None
    """When it was kept; absent while nothing was kept yet."""
