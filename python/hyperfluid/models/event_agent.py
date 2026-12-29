# this file is @generated
import typing as t

from ..serialization import StrEnum


class EventAgent(StrEnum):
    """The AI that took a step for a person. The step stays the person's:
    this names which AI took it, so the activity reads "Builder · for Gaspard · pushed 3 files"
    rather than the person's own click."""

    BUILDER = "builder"
    ASSISTANT = "assistant"
    PLANNER = "planner"


EventAgentLiteral: t.TypeAlias = t.Literal["builder", "assistant", "planner"]
"""The values of :class:`EventAgent`, which arguments take as plain strings too."""
