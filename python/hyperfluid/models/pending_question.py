# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .question_info import QuestionInfo


@dataclasses.dataclass(kw_only=True)
class PendingQuestion(BaseModel):
    """One opencode question request that is CURRENTLY pending (awaiting the
    user's answers), normalized like `PendingPermission`. The list endpoint
    returns ALL pending requests across ALL sessions of the workstation so the
    browser can reconcile prompts it never saw on the socket."""

    id: str
    """Opencode question request id (`que_...`); reply via the
    `.../questions/{rid}/reply` route."""

    questions: list[QuestionInfo]
    """The questions to put to the user, in order."""

    session_id: str
    """Opencode session id (`ses_...`) the request belongs to."""

    call_id: str | None = None
    """The asking tool call's id (`call_...`); matches the message part's
    `call_id` so the UI can render the prompt inline in the thread."""

    message_id: str | None = None
    """Message the asking `question` tool call belongs to (`msg_...`), when
    opencode linked the request to a tool call."""
