# this file is @generated
import typing as t

from ..serialization import StrEnum


class RightsizingDirection(StrEnum):
    """Whether this app's measured CPU usage is above or below what its current plan guarantees."""

    UNDER_SIZED = "underSized"
    OVER_SIZED = "overSized"


RightsizingDirectionLiteral: t.TypeAlias = t.Literal["underSized", "overSized"]
"""The values of :class:`RightsizingDirection`, which arguments take as plain strings too."""
