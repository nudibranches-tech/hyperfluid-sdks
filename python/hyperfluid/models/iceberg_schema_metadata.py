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
class IcebergSchemaMetadata(BaseModel):
    """The `IcebergSchemaMetadata` object."""

    cdc_enabled: bool

    created_at: datetime

    creator_id: UUID

    data_container_id: UUID

    id: UUID

    location: str

    medallion_tier: str

    schema_name: str

    updated_at: datetime

    annotations: dict[str, str] | None = None
    """Annotations mirrored from the `TrinoSchema` CRD metadata when
    `source = Crd`. Empty otherwise."""

    description: str | None = None

    source: ResourceSource | None = None

    status: CrdStatusSnapshot | None = None
