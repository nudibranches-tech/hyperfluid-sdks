# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metadata_storage_config import MetadataStorageConfig
    from .open_data_source_config import OpenDataSourceConfig


@dataclasses.dataclass(kw_only=True)
class UpdateOpenDataPipelineRequest(BaseModel):
    """Edit an open data import of a catalog dataset."""

    destination: MetadataStorageConfig

    source: OpenDataSourceConfig

    schedule: str | None = None
