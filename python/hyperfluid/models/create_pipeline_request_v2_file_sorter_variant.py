# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig, ClassificationConfigParam
    from .file_sorter_destination_config import (
        FileSorterDestinationConfig,
        FileSorterDestinationConfigParam,
    )
    from .file_sorter_routing_config import (
        FileSorterRoutingConfig,
        FileSorterRoutingConfigParam,
    )
    from .file_sorter_source_config import (
        FileSorterSourceConfig,
        FileSorterSourceConfigParam,
    )
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2FileSorterVariant(BaseModel):
    """FileSorter: PDF OCR + Classification + Routing"""

    classification: ClassificationConfig | ClassificationConfigParam

    destination: FileSorterDestinationConfig | FileSorterDestinationConfigParam

    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    routing: FileSorterRoutingConfig | FileSorterRoutingConfigParam

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["file_sorter"] = "file_sorter"


class CreatePipelineRequestV2FileSorterVariantParam(t.TypedDict):
    """The JSON of :class:`CreatePipelineRequestV2FileSorterVariant` as a dict, keyed by its JSON names: methods take either."""

    classification: ClassificationConfig | ClassificationConfigParam

    destination: FileSorterDestinationConfig | FileSorterDestinationConfigParam

    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    routing: FileSorterRoutingConfig | FileSorterRoutingConfigParam

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["file_sorter"]
