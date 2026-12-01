# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_key_limit import LlmKeyLimit, LlmKeyLimitParam


@dataclasses.dataclass(kw_only=True)
class LlmKeyLimitRequest(BaseModel):
    """A higher budget or rate for one of the requester's own API keys."""

    api_key_id: UUID

    limit: LlmKeyLimit


class LlmKeyLimitRequestParam(t.TypedDict):
    """The JSON of :class:`LlmKeyLimitRequest` as a dict, keyed by its JSON names: methods take either."""

    api_key_id: UUID

    limit: LlmKeyLimit | LlmKeyLimitParam
