# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionSettingsUpdatedLog(BaseModel):
    """The `HelmConversionSettingsUpdatedLog` object."""

    harbor_id: UUID

    inference_key_kind: str | None = None
    """`openRouterKey` or `hyperfluidModel` (`anthropicApiKey` and `claudeOauthToken` in entries written before they were retired)."""

    inference_key_secret_id: UUID | None = None

    model: str | None = None
