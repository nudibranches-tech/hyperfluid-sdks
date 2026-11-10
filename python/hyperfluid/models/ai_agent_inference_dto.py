# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentInferenceDto(BaseModel):
    """Inference selection for an agent."""

    provider: str
    """`sapience` (in-cluster LLMaaS, default) or `openrouter` (external)."""

    api_key_secret_id: UUID | None = None
    """Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    API key. Required when `provider` is `openrouter`."""

    endpoint_url: str | None = None
    """TEST-ONLY (#3021): OpenAI-compatible base URL for the `custom` provider."""

    model: str | None = None
    """Model selection. For `sapience`: `sapience:shared/<name>` or
    `sapience:org/<name>`. For `openrouter`: the bare model id
    (e.g. `deepseek/deepseek-chat`)."""


class _AiAgentInferenceDtoParamRequired(t.TypedDict):
    provider: str
    """`sapience` (in-cluster LLMaaS, default) or `openrouter` (external)."""


class AiAgentInferenceDtoParam(_AiAgentInferenceDtoParamRequired, total=False):
    """The JSON of :class:`AiAgentInferenceDto` as a dict, keyed by its JSON names: methods take either."""

    api_key_secret_id: UUID | None
    """Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    API key. Required when `provider` is `openrouter`."""

    endpoint_url: str | None
    """TEST-ONLY (#3021): OpenAI-compatible base URL for the `custom` provider."""

    model: str | None
    """Model selection. For `sapience`: `sapience:shared/<name>` or
    `sapience:org/<name>`. For `openrouter`: the bare model id
    (e.g. `deepseek/deepseek-chat`)."""
