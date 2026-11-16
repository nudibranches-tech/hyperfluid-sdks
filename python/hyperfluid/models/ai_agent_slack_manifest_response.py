# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentSlackManifestResponse(BaseModel):
    """What a Slack workspace needs to host this agent's app."""

    app_token_scope: str
    """The scope of the app-level token to create by hand (a manifest cannot)."""

    manifest: str
    """The app manifest, YAML, named after the agent: paste it in "Create New App →
    From a manifest"."""

    notes: list[str]
    """What the workspace admin should know before installing it."""
