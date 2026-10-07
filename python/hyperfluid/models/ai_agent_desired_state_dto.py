# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiAgentDesiredStateDto(StrEnum):
    """Whether the agent should be running. Stopping and starting is user-driven,
    exactly like a container app: there is no autoscaler and no wake-on-request,
    so a stopped agent answers nothing until someone starts it."""

    RUNNING = "Running"
    STOPPED = "Stopped"


AiAgentDesiredStateDtoLiteral: t.TypeAlias = t.Literal["Running", "Stopped"]
"""The values of :class:`AiAgentDesiredStateDto`, which arguments take as plain strings too."""
