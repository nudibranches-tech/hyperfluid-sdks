# this file is @generated
import typing as t

from ..serialization import StrEnum


class EventAgent(StrEnum):
    """The AI that took a step for a person (UX revision 9.9 F4). The step stays the person's (D13.6):
    this names which AI took it, so the activity reads "Builder · for Gaspard · pushed 3 files"
    rather than the person's own click."""

    BUILDER = "builder"
    ASSISTANT = "assistant"
    PLANNER = "planner"


EventAgentLiteral: t.TypeAlias = t.Literal["builder", "assistant", "planner"]
"""The values of :class:`EventAgent`, which arguments take as plain strings too."""
