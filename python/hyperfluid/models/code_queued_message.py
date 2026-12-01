# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_message_author import CodeMessageAuthor
    from .code_queue_wait import CodeQueueWait
    from .code_queued_attachment import CodeQueuedAttachment


@dataclasses.dataclass(kw_only=True)
class CodeQueuedMessage(BaseModel):
    """A message pending in the session's queue: waiting to be sent, or held by
    the agent, which reads it at its next step."""

    attachments: list[CodeQueuedAttachment]

    author: CodeMessageAuthor

    can_steer: bool
    """"Send now" can join it to the running turn."""

    content: str
    """The text as it will be sent, line comments included."""

    created_at: datetime

    failed: bool
    """Refused or out of delivery attempts: it will not be sent, and can
    only be deleted."""

    id: UUID

    steered: bool
    """The agent holds it and reads it at its next step: it then moves to the
    transcript. It can no longer be edited, deleted or reordered."""

    agent: str | None = None

    command: str | None = None
    """A slash command that runs with `content` as arguments."""

    effort: str | None = None

    last_error: str | None = None

    model: str | None = None

    wait: CodeQueueWait | None = None
