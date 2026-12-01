# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_key_limit_request import LlmKeyLimitRequest, LlmKeyLimitRequestParam


@dataclasses.dataclass(kw_only=True)
class RequestPayloadLlmKeyLimitVariant(BaseModel):
    """The `RequestPayloadLlmKeyLimitVariant` object."""

    kind: t.Literal["llm_key_limit"] = "llm_key_limit"

    payload: LlmKeyLimitRequest


class RequestPayloadLlmKeyLimitVariantParam(t.TypedDict):
    """The JSON of :class:`RequestPayloadLlmKeyLimitVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["llm_key_limit"]

    payload: LlmKeyLimitRequest | LlmKeyLimitRequestParam
