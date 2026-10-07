# this file is @generated
import typing as t

from ..serialization import StrEnum


class ValueFormat(StrEnum):
    """How a numeric cell is displayed (issue #2959)."""

    NUMBER = "number"
    CURRENCY = "currency"
    PERCENT = "percent"
    DURATION = "duration"


ValueFormatLiteral: t.TypeAlias = t.Literal["number", "currency", "percent", "duration"]
"""The values of :class:`ValueFormat`, which arguments take as plain strings too."""
