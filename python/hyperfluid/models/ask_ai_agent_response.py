# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AskAiAgentResponse(BaseModel):
    """The `AskAiAgentResponse` object."""

    answer: str
    """The agent's answer, plain text."""

    session_id: UUID
    """The conversation this answer belongs to — either the id the caller sent, or
    a freshly minted one. Echoed so a client that did not supply one still ends
    up with a conversation it can continue, and so the id format has a single
    authority rather than every caller inventing its own."""
