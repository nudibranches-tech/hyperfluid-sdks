# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelOption(BaseModel):
    """A model the user can run a turn on. `id` is the "providerID/modelID" string
    the message POST forwards to opencode. The list is opencode's OWN view
    (`GET /config/providers`) filtered to the workstation's configured inference
    provider, so every entry is by construction a model opencode can resolve —
    the entrypoint registers the provider's full catalogue in opencode's config
    (`dev-workstations/image/entrypoint.sh`, `configure_opencode_provider`)."""

    id: str
    """"providerID/modelID", e.g. "openrouter/anthropic/claude-3.5-sonnet"."""

    label: str
    """Human label, e.g. "Anthropic: Claude 3.5 Sonnet"."""

    provider: str
    """opencode provider id: "sapience" (in-cluster / local) or "openrouter"
    (remote). The picker groups on it."""

    attachment: bool | None = None
    """The model accepts image input (attachments are handed to it)."""

    context: int | None = None
    """Context window length, when the provider reports it."""

    is_default: bool | None = None
    """True for the model opencode falls back to when a turn sends no explicit
    `model`: opencode's configured `model` (which the entrypoint sets from the
    workstation's `inference.model`, else its curated default). Read live from
    this workstation's opencode, so it is always this workstation's default.
    The picker uses it to name + pre-select the default instead of a generic
    "Auto" entry."""

    provider_name: str | None = None
    """Provider display name as opencode reports it ("OpenRouter",
    "Sapience (in-cluster)"), for the picker's group heading."""

    reasoning: bool | None = None
    """The model emits a reasoning trace."""

    tool_call: bool | None = None
    """The model can call tools — an agentic turn needs this."""
