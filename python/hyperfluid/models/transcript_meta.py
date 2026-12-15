# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TranscriptMeta(BaseModel):
    """What `RunView.transcript` says of the kept transcript, without its parts."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    bytes_: int

    complete: bool

    kept_at: datetime

    parts: int
