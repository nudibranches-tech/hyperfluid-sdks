# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_kind import ChangeKind


@dataclasses.dataclass(kw_only=True)
class CarriedChange(BaseModel):
    """A Change a release carries, as its page lists it."""

    author_id: UUID

    id: UUID

    kind: ChangeKind

    number: int

    title: str
