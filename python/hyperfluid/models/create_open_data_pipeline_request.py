# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metadata_storage_config import MetadataStorageConfig
    from .open_data_source_config import OpenDataSourceConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateOpenDataPipelineRequest(BaseModel):
    """Open Data pipeline request: download open data CSV and load into Iceberg table"""

    destination: MetadataStorageConfig

    pipeline: PipelineMetadata

    source: OpenDataSourceConfig
