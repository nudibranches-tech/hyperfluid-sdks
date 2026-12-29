# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_run_status import PipelineRunStatus


@dataclasses.dataclass(kw_only=True)
class PipelineRun(BaseModel):
    """The `PipelineRun` object."""

    average_step_duration_millis: int

    created_at: datetime

    failures: int

    files_processed: int

    files_scanned: int

    id: UUID

    last_heartbeat_at: datetime

    organization_id: UUID

    pipeline_id: UUID

    run_duration_millis: int

    status: PipelineRunStatus

    updated_at: datetime

    heartbeat_lost: bool | None = None
    """The run still says `Running` but stopped sending heartbeats long enough
    ago that the console has given its in-flight references to someone
    else."""

    pod_name: str | None = None
    """Name of the pod that executed the run, reported by the executor via the
    downward API. Scopes the run's log query to that pod's collected stream; absent falls back to the console-written stream."""
