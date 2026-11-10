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
    from .open_data_source_config import OpenDataSourceConfig, OpenDataSourceConfigParam
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2OpenDataVariant(BaseModel):
    """OpenData: download open data CSV and load into Iceberg table"""

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: OpenDataSourceConfig | OpenDataSourceConfigParam

    type: t.Literal["open_data"] = "open_data"


class CreatePipelineRequestV2OpenDataVariantParam(t.TypedDict):
    """The JSON of :class:`CreatePipelineRequestV2OpenDataVariant` as a dict, keyed by its JSON names: methods take either."""

    destination: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: OpenDataSourceConfig | OpenDataSourceConfigParam

    type: t.Literal["open_data"]
