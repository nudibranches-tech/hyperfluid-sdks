# this file is @generated
import typing as t

from ..serialization import StrEnum


class ForeignConnectionReachability(StrEnum):
    """Whether the environment's task pods have a network path to a foreign row's
    host and port, read from what the operator renders (C26). Advisory only
    (D11): never a control."""

    OPEN = "open"
    NO_PATH = "no_path"
    DISABLED_BY_RULE = "disabled_by_rule"
    UNKNOWN = "unknown"


ForeignConnectionReachabilityLiteral: t.TypeAlias = t.Literal[
    "open", "no_path", "disabled_by_rule", "unknown"
]
"""The values of :class:`ForeignConnectionReachability`, which arguments take as plain strings too."""
