# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamTriageEventKind(StrEnum):
    """What wrote a triage event."""

    TRIAGE = "triage"
    OWNER_VALIDATION = "owner_validation"
    EXPIRY = "expiry"
    REOPEN = "reopen"
    VERDICT_CHANGE = "verdict_change"


RedTeamTriageEventKindLiteral: t.TypeAlias = t.Literal[
    "triage", "owner_validation", "expiry", "reopen", "verdict_change"
]
"""The values of :class:`RedTeamTriageEventKind`, which arguments take as plain strings too."""
