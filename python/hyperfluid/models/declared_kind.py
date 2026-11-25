# this file is @generated
import typing as t

from ..serialization import StrEnum


class DeclaredKind(StrEnum):
    """The values of `DeclaredKind`; others are kept as received."""

    SERVICE_LINK = "service_link"
    PUBLIC_ENDPOINT = "public_endpoint"
    INTERNET_EGRESS = "internet_egress"


DeclaredKindLiteral: t.TypeAlias = t.Literal[
    "service_link", "public_endpoint", "internet_egress"
]
"""The values of :class:`DeclaredKind`, which arguments take as plain strings too."""
