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
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2ContextEnricherVariant(BaseModel):
    """ContextEnricher: enrich Iceberg table rows with L0 abstracts and L1 overviews via LLM"""

    classification: ClassificationConfig | ClassificationConfigParam

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: MetadataStorageConfig | MetadataStorageConfigParam

    type: t.Literal["context_enricher"] = "context_enricher"


class CreatePipelineRequestV2ContextEnricherVariantParam(t.TypedDict):
    """The JSON of :class:`CreatePipelineRequestV2ContextEnricherVariant` as a dict, keyed by its JSON names: methods take either."""

    classification: ClassificationConfig | ClassificationConfigParam

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: MetadataStorageConfig | MetadataStorageConfigParam

    type: t.Literal["context_enricher"]
