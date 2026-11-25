# this file is @generated
import typing as t

from ..serialization import StrEnum


class NetworkDirection(StrEnum):
    """The values of `NetworkDirection`; others are kept as received."""

    INGRESS = "ingress"
    EGRESS = "egress"
    INTERNAL = "internal"


NetworkDirectionLiteral: t.TypeAlias = t.Literal["ingress", "egress", "internal"]
"""The values of :class:`NetworkDirection`, which arguments take as plain strings too."""
