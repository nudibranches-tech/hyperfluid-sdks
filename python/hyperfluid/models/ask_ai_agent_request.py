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
    history of the exchange rather than treating every message as the first."""


class _AskAiAgentRequestParamRequired(t.TypedDict):
    question: str
    """Natural-language question for the agent."""


class AskAiAgentRequestParam(_AskAiAgentRequestParamRequired, total=False):
    """The JSON of :class:`AskAiAgentRequest` as a dict, keyed by its JSON names: methods take either."""

    session_id: UUID | None
    """Conversation this question belongs to, so the agent can answer with the
    history of the exchange rather than treating every message as the first."""
