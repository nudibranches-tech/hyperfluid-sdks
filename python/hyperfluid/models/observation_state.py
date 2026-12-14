# this file is @generated
import typing as t

from ..serialization import StrEnum


class ObservationState(StrEnum):
    """The values of `ObservationState`; others are kept as received."""

    NONE = "none"
    MATCHES = "matches"
    DRIFT = "drift"
    MISSING = "missing"
    UNREADABLE = "unreadable"


ObservationStateLiteral: t.TypeAlias = t.Literal[
    "none", "matches", "drift", "missing", "unreadable"
]
"""The values of :class:`ObservationState`, which arguments take as plain strings too."""
