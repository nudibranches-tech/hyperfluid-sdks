# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_inference_key_kind import HelmConversionInferenceKeyKind


@dataclasses.dataclass(kw_only=True)
class HelmConversionSettingsResponse(BaseModel):
    """The `HelmConversionSettingsResponse` object."""

    inference_key_kind: HelmConversionInferenceKeyKind | None = None

    inference_key_secret_id: UUID | None = None

    model: str | None = None

    platform_default_model: str | None = None
    """The platform default model; absent: the platform sets none."""

    updated_at: datetime | None = None

    updated_by: UUID | None = None
