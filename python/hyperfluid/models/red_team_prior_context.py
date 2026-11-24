# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamPriorContext(StrEnum):
    """The values of `RedTeamPriorContext`; others are kept as received."""

    NONE = "none"
    PARTIAL = "partial"
    FULL = "full"


RedTeamPriorContextLiteral: t.TypeAlias = t.Literal["none", "partial", "full"]
"""The values of :class:`RedTeamPriorContext`, which arguments take as plain strings too."""
