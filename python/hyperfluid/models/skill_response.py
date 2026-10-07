# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SkillResponse(BaseModel):
    """One skill of a registry, with its markdown body.

    `content` is the body **only**: the YAML front matter (including the skill's
    `name` and `description`) is composed by the operator when it renders the
    file into the workstation, so a body that starts with `---` is rejected on
    write."""

    content: str

    name: str

    created_at: datetime | None = None

    description: str | None = None

    id: UUID | None = None
    """`null` for a skill of a platform registry — it has no row."""

    updated_at: datetime | None = None
