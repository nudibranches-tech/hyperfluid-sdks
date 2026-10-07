# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AiAgentInferenceDto(BaseModel):
    """Inference selection for an agent."""

    provider: str
    """`sapience` (in-cluster LLMaaS, default) or `openrouter` (external)."""

    api_key_secret_id: UUID | None | Unset = UNSET
    """Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    API key. Required when `provider` is `openrouter`."""

    endpoint_url: str | None | Unset = UNSET
    """TEST-ONLY (#3021): OpenAI-compatible base URL for the `custom` provider."""

    model: str | None | Unset = UNSET
    """Model selection. For `sapience`: `sapience:shared/<name>` or
    `sapience:org/<name>`. For `openrouter`: the bare model id
    (e.g. `deepseek/deepseek-chat`)."""
