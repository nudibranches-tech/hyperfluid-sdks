# this file is @generated
import typing as t

from ..serialization import StrEnum


class AlertLevel(StrEnum):
    """The values of `AlertLevel`; others are kept as received."""

    WARNING = "warning"
    CRITICAL = "critical"


AlertLevelLiteral: t.TypeAlias = t.Literal["warning", "critical"]
"""The values of :class:`AlertLevel`, which arguments take as plain strings too."""
