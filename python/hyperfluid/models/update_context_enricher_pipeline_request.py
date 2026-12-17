# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig
    from .metadata_storage_config import MetadataStorageConfig


@dataclasses.dataclass(kw_only=True)
class UpdateContextEnricherPipelineRequest(BaseModel):
    """Edit a ContextEnricher pipeline."""

    classification: ClassificationConfig

    destination: MetadataStorageConfig

    source: MetadataStorageConfig

    max_duration_minutes: int | None = None

    schedule: str | None = None
