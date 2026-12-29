# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaGroupsReachability(StrEnum):
    """Whether the brokers answered. A list answers 200 with it set, instead of failing."""

    REACHABLE = "reachable"
    UNREACHABLE = "unreachable"
    SLEEPING = "sleeping"


KafkaGroupsReachabilityLiteral: t.TypeAlias = t.Literal[
    "reachable", "unreachable", "sleeping"
]
"""The values of :class:`KafkaGroupsReachability`, which arguments take as plain strings too."""
