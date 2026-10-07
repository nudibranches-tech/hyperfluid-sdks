# this file is @generated
import typing as t

from ..serialization import StrEnum


class SkillRegistryScopeDto(StrEnum):
    """Where a registry comes from. Same two values as the CRD's
    `WorkstationSkillRegistryScope`, re-declared here because the CRD type is a
    `schemars` type and the API surface is a `utoipa` one."""

    PLATFORM = "platform"
    HARBOR = "harbor"


SkillRegistryScopeDtoLiteral: t.TypeAlias = t.Literal["platform", "harbor"]
"""The values of :class:`SkillRegistryScopeDto`, which arguments take as plain strings too."""
