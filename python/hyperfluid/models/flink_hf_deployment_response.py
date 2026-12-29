# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_deployment_mode_dto import FlinkDeploymentModeDto


@dataclasses.dataclass(kw_only=True)
class FlinkHfDeploymentResponse(BaseModel):
    """The `FlinkHfDeploymentResponse` object."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    mode: FlinkDeploymentModeDto

    name: str

    organization_id: UUID

    phase: str

    ram_mib: int

    spec: dict[str, t.Any]
    """The request as it was sent: no default is added to it."""

    updated_at: datetime

    vcpu_millis: int
    """The footprint counted against the organization's compute quota, at the deployment's
    ceiling."""

    created_by: UUID | None = None

    job_state: str | None = None

    last_checkpoint_at: datetime | None = None

    last_savepoint_path: str | None = None

    lifecycle_state: str | None = None

    message: str | None = None
