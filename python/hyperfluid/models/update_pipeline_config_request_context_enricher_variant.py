# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig, ClassificationConfigParam
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestContextEnricherVariant(BaseModel):
    """The `UpdatePipelineConfigRequestContextEnricherVariant` object."""

    classification: ClassificationConfig

    destination: MetadataStorageConfig

    source: MetadataStorageConfig

    type: t.Literal["context_enricher"] = "context_enricher"

    max_duration_minutes: int | None = None

    schedule: str | None = None


class _UpdatePipelineConfigRequestContextEnricherVariantParamRequired(t.TypedDict):
    classification: ClassificationConfig | ClassificationConfigParam

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    source: MetadataStorageConfig | MetadataStorageConfigParam

    type: t.Literal["context_enricher"]


class UpdatePipelineConfigRequestContextEnricherVariantParam(
    _UpdatePipelineConfigRequestContextEnricherVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestContextEnricherVariant` as a dict, keyed by its JSON names: methods take either."""

    max_duration_minutes: int | None

    schedule: str | None
