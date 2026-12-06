# this file is @generated
import typing as t

from ..serialization import StrEnum


class AvailabilityState(StrEnum):
    """Whether the availability chart has anything to show."""

    OK = "ok"
    NO_CAPACITY_DATA = "no_capacity_data"


AvailabilityStateLiteral: t.TypeAlias = t.Literal["ok", "no_capacity_data"]
"""The values of :class:`AvailabilityState`, which arguments take as plain strings too."""
