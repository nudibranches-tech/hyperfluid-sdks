# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .skill_registry_ref_dto import SkillRegistryRefDto


@dataclasses.dataclass(kw_only=True)
class WorkstationSkillRegistriesResponse(BaseModel):
    """A workstation's attached registries, as read back from its CR."""

    skill_registries: list[SkillRegistryRefDto]
