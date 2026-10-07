# this file is @generated
import typing as t

from ..serialization import StrEnum


class AgentRequestKind(StrEnum):
    """Which workstation surface a recorded agent request came through."""

    PROMPT = "prompt"
    PERMISSION_REPLY = "permission_reply"
    QUESTION_REPLY = "question_reply"
    PERMISSION_POLICY_CHANGE = "permission_policy_change"
    INLINE_EDIT_INSTRUCTION = "inline_edit_instruction"


AgentRequestKindLiteral: t.TypeAlias = t.Literal[
    "prompt",
    "permission_reply",
    "question_reply",
    "permission_policy_change",
    "inline_edit_instruction",
]
"""The values of :class:`AgentRequestKind`, which arguments take as plain strings too."""
