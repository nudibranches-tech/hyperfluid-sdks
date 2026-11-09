# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2PageSplitterVariant(BaseModel):
    """PageSplitter: splits OCR'd documents by page number"""

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: MetadataStorageConfig | MetadataStorageConfigParam

    type: t.Literal["page_splitter"] = "page_splitter"


class CreatePipelineRequestV2PageSplitterVariantParam(t.TypedDict):
    """The JSON of :class:`CreatePipelineRequestV2PageSplitterVariant` as a dict, keyed by its JSON names: methods take either."""

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: MetadataStorageConfig | MetadataStorageConfigParam

    type: t.Literal["page_splitter"]
