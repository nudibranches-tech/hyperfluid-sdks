# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig
    from .metadata_storage_config import MetadataStorageConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateContextEnricherPipelineRequest(BaseModel):
    """Context Enricher pipeline request: enrich Iceberg table with L0/L1 abstracts via LLM.
    Reads content (L2) from a source table, writes enriched rows (content + L0 + L1) to a destination table.
    Enables lineage: object storage → OCR → ice_raw → hippocampe → ice_enriched"""

    classification: ClassificationConfig

    destination: MetadataStorageConfig

    pipeline: PipelineMetadata

    source: MetadataStorageConfig
