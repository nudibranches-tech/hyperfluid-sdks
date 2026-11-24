# this file is @generated
import typing as t

from ..serialization import StrEnum


class Confidence(StrEnum):
    """The values of `Confidence`; others are kept as received."""

    LOW = "low"
    MEDIUM = "medium"
    HIGH = "high"


ConfidenceLiteral: t.TypeAlias = t.Literal["low", "medium", "high"]
"""The values of :class:`Confidence`, which arguments take as plain strings too."""
