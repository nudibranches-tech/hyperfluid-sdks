# this file is @generated
import typing as t

from ..serialization import StrEnum


class ApplyState(StrEnum):
    """The values of `ApplyState`; others are kept as received."""

    QUEUED = "queued"
    APPLIED = "applied"
    BOUNCED = "bounced"


ApplyStateLiteral: t.TypeAlias = t.Literal["queued", "applied", "bounced"]
"""The values of :class:`ApplyState`, which arguments take as plain strings too."""
