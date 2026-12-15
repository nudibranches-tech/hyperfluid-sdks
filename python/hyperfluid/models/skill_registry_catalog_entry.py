# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .skill_registry_scope_dto import SkillRegistryScopeDto


@dataclasses.dataclass(kw_only=True)
class SkillRegistryCatalogEntry(BaseModel):
    """One catalog row: everything the picker needs, no skill bodies."""

    auto_attach: bool

    file_count: int
    """Total number of supporting files across the registry's skills (a count,
    never content)."""

    has_root_doc: bool
    """Whether the registry ships a `REGISTRY.md`."""

    name: str
    """The value to put in a workstation's `skill_registries[].name`."""

    read_only: bool

    revision: int

    scope: SkillRegistryScopeDto

    skill_count: int

    description: str | None = None

    display_name: str | None = None

    id: UUID | None = None
    """`null` for a platform registry."""

    updated_at: datetime | None = None
