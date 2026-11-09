# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .skill_registry_scope_dto import (
        SkillRegistryScopeDto,
        SkillRegistryScopeDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class SkillRegistryRefDto(BaseModel):
    """A registry a workstation attaches, by name + scope. The wire field on
    `DevWorkstation.spec` is snake_case `skill_registries`; this is one element
    of it."""

    name: str
    """Registry name (the CR name, and the directory it is mounted at inside the
    pod: `/run/skills/<name>`)."""

    scope: SkillRegistryScopeDto | None = None


class _SkillRegistryRefDtoParamRequired(t.TypedDict):
    name: str
    """Registry name (the CR name, and the directory it is mounted at inside the
    pod: `/run/skills/<name>`)."""


class SkillRegistryRefDtoParam(_SkillRegistryRefDtoParamRequired, total=False):
    """The JSON of :class:`SkillRegistryRefDto` as a dict, keyed by its JSON names: methods take either."""

    scope: SkillRegistryScopeDto | SkillRegistryScopeDtoLiteral
