# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Line(BaseModel):
    """One line of the release notes, with the Change it comes from."""

    author: UUID

    change_id: UUID

    change_number: int
    """`C-<n>`."""

    text: str

    item_key: str | None = None
    """The Spec item the line is about (`<feature>/<kind>/<id>`); absent on a line that names no
    item (a Withdrawn Change, a note for users)."""
