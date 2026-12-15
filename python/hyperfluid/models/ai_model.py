# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inference_provider import InferenceProvider, InferenceProviderLiteral


@dataclasses.dataclass(kw_only=True)
class AiModel(BaseModel):
    """The provider, the model and the key a catalog calls. The key is never here: `secret_id` is the
    id of a console secret, read server-side at call time and never returned by any route."""

    model: str
    """`sapience:flavor|shared|org/<name>` for Sapience, the provider's own id otherwise
    (`anthropic/claude-sonnet-4.5` on OpenRouter, `claude-sonnet-4-5` on Anthropic)."""

    provider: InferenceProvider

    secret_id: UUID | None = None
    """The org-scoped `plaintext` secret holding the key: required for `openrouter` and `claude`,
    absent for `sapience`, which needs no key."""


class _AiModelParamRequired(t.TypedDict):
    model: str
    """`sapience:flavor|shared|org/<name>` for Sapience, the provider's own id otherwise
    (`anthropic/claude-sonnet-4.5` on OpenRouter, `claude-sonnet-4-5` on Anthropic)."""

    provider: InferenceProvider | InferenceProviderLiteral


class AiModelParam(_AiModelParamRequired, total=False):
    """The JSON of :class:`AiModel` as a dict, keyed by its JSON names: methods take either."""

    secret_id: UUID | None
    """The org-scoped `plaintext` secret holding the key: required for `openrouter` and `claude`,
    absent for `sapience`, which needs no key."""
