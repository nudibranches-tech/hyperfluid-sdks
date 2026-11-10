# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_kind_external_response import DataDockKindExternalResponse
    from .data_dock_status import DataDockStatus
    from .effective_volume_backend import EffectiveVolumeBackend


@dataclasses.dataclass(kw_only=True)
class DataDockExternalResponseData(BaseModel):
    """External API response — strips infra details (namespaces) from user-facing endpoints."""

    connection_kind: DataDockKindExternalResponse

    description: str

    harbor_id: UUID

    host: str

    id: UUID

    name: str

    port: int

    refresh_interval: int

    slug: str

    status: DataDockStatus

    effective_volume_backend: EffectiveVolumeBackend | None = None

    refreshed_at: datetime | None = None
