# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_settings_updated_log import HelmConversionSettingsUpdatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionSettingsUpdatedVariant(BaseModel):
    """An environment's Helm Conversion settings changed (inference key, its kind, the model)."""

    data: HelmConversionSettingsUpdatedLog

    type: t.Literal["helm_conversion_settings_updated"] = (
        "helm_conversion_settings_updated"
    )
