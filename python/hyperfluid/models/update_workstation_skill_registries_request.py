# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .skill_registry_ref_dto import SkillRegistryRefDto


@dataclasses.dataclass(kw_only=True)
class UpdateWorkstationSkillRegistriesRequest(BaseModel):
    """Replace a workstation's attached registries."""

    skill_registries: list[SkillRegistryRefDto]
    """The complete new list — this is a replace, not a merge, so an empty list
    detaches everything. Capped at
    `MAX_SKILL_REGISTRIES_PER_WORKSTATION`."""
