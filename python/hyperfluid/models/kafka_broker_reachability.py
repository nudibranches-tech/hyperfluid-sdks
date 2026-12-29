# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaBrokerReachability(StrEnum):
    """The values of `KafkaBrokerReachability`; others are kept as received."""

    REACHABLE = "reachable"
    UNREACHABLE = "unreachable"
    SLEEPING = "sleeping"


KafkaBrokerReachabilityLiteral: t.TypeAlias = t.Literal[
    "reachable", "unreachable", "sleeping"
]
"""The values of :class:`KafkaBrokerReachability`, which arguments take as plain strings too."""
