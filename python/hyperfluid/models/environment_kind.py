# this file is @generated
import typing as t

from ..serialization import StrEnum


class EnvironmentKind(StrEnum):
    """The values of `EnvironmentKind`; others are kept as received."""

    STAGING = "staging"
    PRODUCTION = "production"


EnvironmentKindLiteral: t.TypeAlias = t.Literal["staging", "production"]
"""The values of :class:`EnvironmentKind`, which arguments take as plain strings too."""
