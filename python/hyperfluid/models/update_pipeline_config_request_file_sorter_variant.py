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


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestFileSorterVariant(BaseModel):
    """The `UpdatePipelineConfigRequestFileSorterVariant` object."""

    classification: ClassificationConfig

    destination: FileSorterDestinationConfig

    metadata_storage: MetadataStorageConfig

    routing: FileSorterRoutingConfig

    source: FileSorterSourceConfig

    type: t.Literal["file_sorter"] = "file_sorter"

    max_duration_minutes: int | None = None

    schedule: str | None = None


class _UpdatePipelineConfigRequestFileSorterVariantParamRequired(t.TypedDict):
    classification: ClassificationConfig | ClassificationConfigParam

    destination: FileSorterDestinationConfig | FileSorterDestinationConfigParam

    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam

    routing: FileSorterRoutingConfig | FileSorterRoutingConfigParam

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["file_sorter"]


class UpdatePipelineConfigRequestFileSorterVariantParam(
    _UpdatePipelineConfigRequestFileSorterVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestFileSorterVariant` as a dict, keyed by its JSON names: methods take either."""

    max_duration_minutes: int | None

    schedule: str | None
