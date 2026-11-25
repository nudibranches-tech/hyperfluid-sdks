# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamIncompleteReason(StrEnum):
    """Why a run ended `incomplete`, as served. The runner's own reasons are
    named; any other value the bundle carried (it matches
    `^[a-z0-9_]{1,64}$`, S1) is served as `other`, so the run response carries
    no text chosen inside the pod."""

    BUDGET_EXHAUSTED = "budget_exhausted"
    AGENT_DEADLINE = "agent_deadline"
    ENGINE_EXITED = "engine_exited"
    PARENT_ENDED_WITHOUT_TERMINAL_STATE = "parent_ended_without_terminal_state"
    COVERAGE_INVALID = "coverage_invalid"
    OTHER = "other"


RedTeamIncompleteReasonLiteral: t.TypeAlias = t.Literal[
    "budget_exhausted",
    "agent_deadline",
    "engine_exited",
    "parent_ended_without_terminal_state",
    "coverage_invalid",
    "other",
]
"""The values of :class:`RedTeamIncompleteReason`, which arguments take as plain strings too."""
