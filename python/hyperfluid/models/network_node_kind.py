# this file is @generated
import typing as t

from ..serialization import StrEnum


class NetworkNodeKind(StrEnum):
    """The values of `NetworkNodeKind`; others are kept as received."""

    RESOURCE = "resource"
    EXTERNAL = "external"
    GATEWAY = "gateway"
    PLATFORM = "platform"
    RESTRICTED = "restricted"


NetworkNodeKindLiteral: t.TypeAlias = t.Literal[
    "resource", "external", "gateway", "platform", "restricted"
]
"""The values of :class:`NetworkNodeKind`, which arguments take as plain strings too."""
