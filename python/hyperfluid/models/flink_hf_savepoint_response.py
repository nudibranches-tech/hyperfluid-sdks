# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_savepoint_trigger_dto import FlinkSavepointTriggerDto


@dataclasses.dataclass(kw_only=True)
class FlinkHfSavepointResponse(BaseModel):
    """The `FlinkHfSavepointResponse` object."""

    created_at: datetime

    deployment_name: str

    harbor_id: UUID

    id: UUID

    organization_id: UUID

    phase: str

    trigger: FlinkSavepointTriggerDto

    updated_at: datetime

    completed_at: datetime | None = None

    created_by: UUID | None = None

    deployment_id: UUID | None = None
    """Absent once the deployment is deleted: the savepoint stays and can be restored from."""

    message: str | None = None

    name: str | None = None

    path: str | None = None
