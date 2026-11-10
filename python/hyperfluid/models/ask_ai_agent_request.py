# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AskAiAgentRequest(BaseModel):
    """The `AskAiAgentRequest` object."""

    question: str
    """Natural-language question for the agent."""

    session_id: UUID | None | Unset = UNSET
    """Conversation this question belongs to, so the agent can answer with the
    history of the exchange rather than treating every message as the first.

    Omit it to start a new conversation — the response carries the id that was
    minted, and sending it back on the next question continues the thread. Mail
    needs no equivalent: it derives its conversation from the message headers.

    This id IS the conversation's key: the same value comes back from
    `GET …/sessions` and addresses the transcript and delete routes. Typed as a
    `Uuid` so a value the read routes could not accept is rejected here rather
    than reaching the agent."""


class _AskAiAgentRequestParamRequired(t.TypedDict):
    question: str
    """Natural-language question for the agent."""


class AskAiAgentRequestParam(_AskAiAgentRequestParamRequired, total=False):
    """The JSON of :class:`AskAiAgentRequest` as a dict, keyed by its JSON names: methods take either."""

    session_id: UUID | None
    """Conversation this question belongs to, so the agent can answer with the
    history of the exchange rather than treating every message as the first.

    Omit it to start a new conversation — the response carries the id that was
    minted, and sending it back on the next question continues the thread. Mail
    needs no equivalent: it derives its conversation from the message headers.

    This id IS the conversation's key: the same value comes back from
    `GET …/sessions` and addresses the transcript and delete routes. Typed as a
    `Uuid` so a value the read routes could not accept is rejected here rather
    than reaching the agent."""
