# this file is @generated
import typing as t

from ..serialization import StrEnum


class DecisionSurface(StrEnum):
    """A decision API a serving exposes (`docs/architecture/decision-models.md` §3)."""

    SYSTEMONE = "systemone"
    SCORE = "score"
    CHAT_LOGPROBS = "chat-logprobs"


DecisionSurfaceLiteral: t.TypeAlias = t.Literal["systemone", "score", "chat-logprobs"]
"""The values of :class:`DecisionSurface`, which arguments take as plain strings too."""
