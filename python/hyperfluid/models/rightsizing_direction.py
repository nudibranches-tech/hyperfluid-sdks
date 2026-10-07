# this file is @generated
import typing as t

from ..serialization import StrEnum


class RightsizingDirection(StrEnum):
    """Which way (if any) this app's measured CPU usage diverges from its
    current plan — the banner variant for #3636's advisory surface."""

    UNDER_SIZED = "underSized"
    OVER_SIZED = "overSized"


RightsizingDirectionLiteral: t.TypeAlias = t.Literal["underSized", "overSized"]
"""The values of :class:`RightsizingDirection`, which arguments take as plain strings too."""
