# this file is @generated
import typing as t

from ..serialization import StrEnum


class MessageRole(StrEnum):
    """Role of a normalized chat message. Opencode emits `user` / `assistant`;
    anything else (system, tool) is collapsed to `assistant` for the MVP
    rendering, which only distinguishes the two bubbles."""

    USER = "user"
    ASSISTANT = "assistant"


MessageRoleLiteral: t.TypeAlias = t.Literal["user", "assistant"]
"""The values of :class:`MessageRole`, which arguments take as plain strings too."""
