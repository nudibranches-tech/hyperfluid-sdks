# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .skill_registry_scope_dto import SkillRegistryScopeDto
    from .skill_response import SkillResponse


@dataclasses.dataclass(kw_only=True)
class SkillRegistryResponse(BaseModel):
    """A registry with all of its skills — the editor's payload."""

    auto_attach: bool
    """Console policy: the create wizard pre-checks this registry. Always
    `false` for a platform registry other than the stock essentials one,
    which the wizard pre-checks by name."""

    name: str
    """Slug. Immutable once created: it is the CR name and the in-pod mount
    directory, so renaming would move every attached workstation's path."""

    read_only: bool
    """`true` for platform registries: they are installed by the chart and no
    console call can change them."""

    revision: int
    """Bumped on every mutation; stamped onto the projected CR so the operator
    can tell a real change from a re-apply."""

    scope: SkillRegistryScopeDto

    skills: list[SkillResponse]

    created_at: datetime | None = None

    description: str | None = None

    display_name: str | None = None

    id: UUID | None = None
    """`null` for a platform registry (no DB row; address it by `name`)."""

    root_doc: str | None = None
    """`REGISTRY.md` — registry-level instructions merged into the agent's
    system context."""

    updated_at: datetime | None = None
