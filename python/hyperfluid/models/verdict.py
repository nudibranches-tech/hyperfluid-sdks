# this file is @generated
import typing as t

from ..serialization import StrEnum


class Verdict(StrEnum):
    """The values of `Verdict`; others are kept as received."""

    CONFIRMED = "confirmed"
    NEEDS_VALIDATION = "needs_validation"
    REJECTED = "rejected"


VerdictLiteral: t.TypeAlias = t.Literal["confirmed", "needs_validation", "rejected"]
"""The values of :class:`Verdict`, which arguments take as plain strings too."""
