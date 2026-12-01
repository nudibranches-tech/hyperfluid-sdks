# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeSendMessageResponse(BaseModel):
    """The `CodeSendMessageResponse` object."""

    queued: bool
    """The message is pending in the session's queue, not in the transcript
    yet: the agent is running a turn and reads it at its next step, or it
    waits for the end of the turn (a slash command, a change of model or
    agent) or for the sandbox (asleep or starting; the request also woke
    it)."""
