# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .compute_dock_partition_status import ComputeDockPartitionStatus


@dataclasses.dataclass(kw_only=True)
class ComputeDockResponse(BaseModel):
    """The `ComputeDockResponse` object."""

    created_at: datetime

    enabled: bool

    engine: str

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    slug: str

    tags: list[str]

    updated_at: datetime

    description: str | None = None

    partitions: list[ComputeDockPartitionStatus] | None = None

    phase: str | None = None

    rest_endpoint: str | None = None

    ssh_endpoint: str | None = None
