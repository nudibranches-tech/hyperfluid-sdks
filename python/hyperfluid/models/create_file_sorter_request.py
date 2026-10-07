# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig
    from .file_sorter_destination_config import FileSorterDestinationConfig
    from .file_sorter_routing_config import FileSorterRoutingConfig
    from .file_sorter_source_config import FileSorterSourceConfig
    from .metadata_storage_config import MetadataStorageConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateFileSorterRequest(BaseModel):
    """FileSorter pipeline request with semantic groupings"""

    classification: ClassificationConfig

    destination: FileSorterDestinationConfig

    metadata_storage: MetadataStorageConfig

    pipeline: PipelineMetadata

    routing: FileSorterRoutingConfig

    source: FileSorterSourceConfig
