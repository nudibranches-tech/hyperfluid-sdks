# this file is @generated
import typing as t

from ..serialization import StrEnum


class IdentityLoginEndpointKind(StrEnum):
    """The values of `IdentityLoginEndpointKind`; others are kept as received."""

    INTERNAL = "internal"
    INTERNET = "internet"


IdentityLoginEndpointKindLiteral: t.TypeAlias = t.Literal["internal", "internet"]
"""The values of :class:`IdentityLoginEndpointKind`, which arguments take as plain strings too."""
