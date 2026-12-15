# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .transcript_shape import TranscriptShape


@dataclasses.dataclass(kw_only=True)
class TranscriptMeta(BaseModel):
    """What `RunView.transcript` says of the kept transcript, without its messages."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    bytes_: int

    complete: bool

    kept_at: datetime

    parts: int
    """How many messages (or, for `parts`, parts) it holds."""

    shape: TranscriptShape

    note: str | None = None
    """Why there is none, or part of it is left out."""
