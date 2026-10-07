# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metadata_storage_config import MetadataStorageConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreatePageSplitterPipelineRequest(BaseModel):
    """PageSplitter pipeline request: splits OCR'd documents by page markers"""

    destination: MetadataStorageConfig

    pipeline: PipelineMetadata

    source: MetadataStorageConfig
