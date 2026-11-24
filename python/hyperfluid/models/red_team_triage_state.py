# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamTriageState(StrEnum):
    """The values of `RedTeamTriageState`; others are kept as received."""

    OPEN = "open"
    ACCEPTED_RISK = "accepted_risk"
    FIXED = "fixed"
    FALSE_POSITIVE = "false_positive"


RedTeamTriageStateLiteral: t.TypeAlias = t.Literal[
    "open", "accepted_risk", "fixed", "false_positive"
]
"""The values of :class:`RedTeamTriageState`, which arguments take as plain strings too."""
