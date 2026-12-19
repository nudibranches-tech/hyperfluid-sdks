# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GroupView(BaseModel):
    """The `GroupView` object."""

    by_platform: bool

    id: UUID

    name: str

    added_by: UUID | None = None
