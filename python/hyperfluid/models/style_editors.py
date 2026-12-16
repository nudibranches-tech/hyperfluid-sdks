# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StyleEditors(BaseModel):
    """The team that edits the Style besides the catalog admins."""

    group_id: UUID | None = None

    group_name: str | None = None
