# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamTriageActorKind(StrEnum):
    """Who wrote a triage event: a member, a run, or the platform's sweep."""

    USER = "user"
    SERVICE_ACCOUNT = "service_account"
    RUN = "run"
    SYSTEM = "system"


RedTeamTriageActorKindLiteral: t.TypeAlias = t.Literal[
    "user", "service_account", "run", "system"
]
"""The values of :class:`RedTeamTriageActorKind`, which arguments take as plain strings too."""
