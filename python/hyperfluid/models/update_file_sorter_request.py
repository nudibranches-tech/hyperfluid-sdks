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


@dataclasses.dataclass(kw_only=True)
class UpdateFileSorterRequest(BaseModel):
    """Edit a FileSorter pipeline."""

    classification: ClassificationConfig

    destination: FileSorterDestinationConfig

    metadata_storage: MetadataStorageConfig

    routing: FileSorterRoutingConfig

    source: FileSorterSourceConfig

    max_duration_minutes: int | None = None

    schedule: str | None = None
