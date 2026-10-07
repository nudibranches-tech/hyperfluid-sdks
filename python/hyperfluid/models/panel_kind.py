# this file is @generated
import typing as t

from ..serialization import StrEnum


class PanelKind(StrEnum):
    """The values of `PanelKind`; others are kept as received."""

    TIMESERIES = "timeseries"
    STAT = "stat"


PanelKindLiteral: t.TypeAlias = t.Literal["timeseries", "stat"]
"""The values of :class:`PanelKind`, which arguments take as plain strings too."""
