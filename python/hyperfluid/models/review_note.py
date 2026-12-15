# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .note_source import NoteSource


@dataclasses.dataclass(kw_only=True)
class ReviewNote(BaseModel):
    """What only the AI or a person can say: never a badge."""

    about: list[str]
    """Item keys it is about."""

    id: str

    source: NoteSource

    text: str
