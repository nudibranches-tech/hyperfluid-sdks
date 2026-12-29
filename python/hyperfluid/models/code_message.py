# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_message_author import CodeMessageAuthor
    from .message_part import MessagePart
    from .message_retry import MessageRetry
    from .message_role import MessageRole


@dataclasses.dataclass(kw_only=True)
class CodeMessage(BaseModel):
    """A message of the session's conversation: opencode's, normalized, plus who
    sent it. `author` is absent on assistant messages and on user messages the
    console did not send (a slash command, a terminal client)."""

    completed: bool
    """Whether opencode marked the message finished (`info.time.completed`).
    `false` on the assistant message of a turn still streaming — the UI
    uses this to decide which message hosts the live thinking indicator,
    so a follow-up send can't briefly animate the PREVIOUS turn's message."""

    content: str
    """Concatenated text of every `text` part, in order."""

    created_at: str
    """ISO-8601 timestamp derived from opencode's `info.time.created` (epoch ms)."""

    id: str
    """Opencode message id (`msg_...`)."""

    parts: list[MessagePart]
    """Ordered agentic parts: prose, reasoning, tool calls, patches."""

    role: MessageRole

    session_id: str

    completed_at: str | None = None
    """ISO-8601 time the message was finished, once it is."""

    cost: float | None = None
    """Cost in USD for the turn, if reported."""

    error: str | None = None
    """Human-readable failure of the turn, when opencode aborted it
    (`info.error`, e.g. a provider rejecting the API key). The UI renders it
    as an error callout in the assistant bubble — without this, a failed
    turn shows as an EMPTY assistant message and looks like a mystery
    instead of an actionable error."""

    interrupted: bool | None = None
    """The user stopped the turn while this message was written."""

    retry: MessageRetry | None = None

    tokens: int | None = None
    """Total tokens for the turn, if opencode reported a step-finish."""

    author: CodeMessageAuthor | None = None
