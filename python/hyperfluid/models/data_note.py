# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_note_code import DataNoteCode


@dataclasses.dataclass(kw_only=True)
class DataNote(BaseModel):
    """One consequence of a pin for the environment's data or runtime. A Spec note
    names an entity (and a field or state); `app_missing` and `will_reset` name
    `app` or `runtime`."""

    code: DataNoteCode

    entity: str

    field: str | None = None

    state: str | None = None
