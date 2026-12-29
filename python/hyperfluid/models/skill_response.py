# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .skill_file_dto import SkillFileDto


@dataclasses.dataclass(kw_only=True)
class SkillResponse(BaseModel):
    """One skill of a registry, with its markdown body."""

    content: str

    files: list[SkillFileDto]
    """Supporting files, ordered by path. Empty when the skill is a body only."""

    name: str

    created_at: datetime | None = None

    description: str | None = None

    id: UUID | None = None
    """`null` for a skill of a platform registry — it has no row."""

    updated_at: datetime | None = None
