# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateDevWorkstationRequest(BaseModel):
    """Partial update of a workstation's inference settings. Every field is
    optional; only present fields are applied to the CR `spec.inference`."""

    inference_model: str | None | Unset = UNSET
    """Provider-qualified opencode model id to default to. When present (even
    empty), replaces the workstation's default model; an empty string clears
    it so the entrypoint's curated default applies again."""

    inference_provider: str | None | Unset = UNSET
    """Inference provider: `sapience` (in-cluster LLMaaS), `openrouter`
    (external), or `claude` (Claude Code as the workstation agent). When
    present, replaces the workstation's provider."""

    openrouter_key_secret_id: UUID | None | Unset = UNSET
    """Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    API key. When present, replaces the workstation's key secret reference."""
