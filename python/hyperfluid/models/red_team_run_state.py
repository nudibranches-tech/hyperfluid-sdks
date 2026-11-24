# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamRunState(StrEnum):
    """`red_team_runs.status`. `complete` and `incomplete` are the skill's two
    terminal states; `failed` and `cancelled` are the platform's."""

    PENDING = "pending"
    RUNNING = "running"
    CANCELLING = "cancelling"
    COMPLETE = "complete"
    INCOMPLETE = "incomplete"
    FAILED = "failed"
    CANCELLED = "cancelled"


RedTeamRunStateLiteral: t.TypeAlias = t.Literal[
    "pending", "running", "cancelling", "complete", "incomplete", "failed", "cancelled"
]
"""The values of :class:`RedTeamRunState`, which arguments take as plain strings too."""
