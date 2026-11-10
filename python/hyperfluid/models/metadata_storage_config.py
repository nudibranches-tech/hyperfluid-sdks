# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MetadataStorageConfig(BaseModel):
    """Metadata storage configuration (Trino/Iceberg for document metadata)"""

    data_container_id: UUID
    """Data Container ID for the Iceberg catalog (DataDock is resolved automatically)"""

    schema_name: str
    """Trino schema name"""

    table_name: str
    """Trino table name"""


class MetadataStorageConfigParam(t.TypedDict):
    """The JSON of :class:`MetadataStorageConfig` as a dict, keyed by its JSON names: methods take either."""

    data_container_id: UUID
    """Data Container ID for the Iceberg catalog (DataDock is resolved automatically)"""

    schema_name: str
    """Trino schema name"""

    table_name: str
    """Trino table name"""
