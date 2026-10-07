# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkstationTemplateScopeDto(StrEnum):
    """Visibility scope of a workstation template."""

    PLATFORM = "platform"
    ORG = "org"
    USER = "user"


WorkstationTemplateScopeDtoLiteral: t.TypeAlias = t.Literal["platform", "org", "user"]
"""The values of :class:`WorkstationTemplateScopeDto`, which arguments take as plain strings too."""
