# this file is @generated
import typing as t

from ..serialization import StrEnum


class SkillRegistryScopeDto(StrEnum):
    """Where a registry comes from."""

    PLATFORM = "platform"
    HARBOR = "harbor"


SkillRegistryScopeDtoLiteral: t.TypeAlias = t.Literal["platform", "harbor"]
"""The values of :class:`SkillRegistryScopeDto`, which arguments take as plain strings too."""
