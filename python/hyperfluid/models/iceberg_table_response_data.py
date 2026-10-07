# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .crd_status_snapshot import CrdStatusSnapshot
    from .resource_source import ResourceSource


@dataclasses.dataclass(kw_only=True)
class IcebergTableResponseData(BaseModel):
    """The `IcebergTableResponseData` object."""

    annotations: dict[str, str]
    """Metadata annotations copied from the CRD when `source = Crd`. The UI
    surfaces well-known keys (e.g. `hyperfluid.nudibranches.tech/source`,
    `hyperfluid.nudibranches.tech/pipeline`) as coloured badges."""

    created_at: datetime

    creator_id: UUID

    data_container_id: UUID

    ddl_statement: str

    id: UUID

    medallion_tier: str

    schema_id: UUID

    schema_name: str

    source: ResourceSource

    table_name: str

    updated_at: datetime

    status: CrdStatusSnapshot | None = None
