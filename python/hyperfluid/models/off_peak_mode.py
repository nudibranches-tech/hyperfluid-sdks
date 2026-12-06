# this file is @generated
import typing as t

from ..serialization import StrEnum


class OffPeakMode(StrEnum):
    """How a pipeline relates to the platform's off-peak windows (ADR-0084 D17)."""

    ONLY = "only"


OffPeakModeLiteral: t.TypeAlias = t.Literal["only"]
"""The values of :class:`OffPeakMode`, which arguments take as plain strings too."""
