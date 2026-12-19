# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScopeKind(StrEnum):
    """The values of `ScopeKind`; others are kept as received."""

    ORGANIZATION = "organization"
    ENVIRONMENTS = "environments"


ScopeKindLiteral: t.TypeAlias = t.Literal["organization", "environments"]
"""The values of :class:`ScopeKind`, which arguments take as plain strings too."""
