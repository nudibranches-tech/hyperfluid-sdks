# this file is @generated
import typing as t

from ..serialization import StrEnum


class ForeignConnectionReachability(StrEnum):
    """Whether the environment's task pods have a network path to a foreign row's
    host and port, read from the egress the task pods resolve to.
    Advisory only: never a control."""

    OPEN = "open"
    NO_PATH = "no_path"
    UNKNOWN = "unknown"


ForeignConnectionReachabilityLiteral: t.TypeAlias = t.Literal[
    "open", "no_path", "unknown"
]
"""The values of :class:`ForeignConnectionReachability`, which arguments take as plain strings too."""
