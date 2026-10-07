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
    else.

    Nothing ever flips such a row to a terminal status — a pod killed
    outright simply stops beating — so without this a dead run is
    indistinguishable from a working one. Computed on read, so it is true
    of rows written long before this field existed. Always `false` for a
    run that is not `Running`.

    Optional on the wire: a client built from this spec must still be able
    to read a console that predates the field, which is the normal state
    during a rolling deploy, or whenever someone's CLI is newer than their
    cluster. Absent means "no opinion", which reads the same as `false`."""

    pod_name: str | None = None
    """Name of the pod that executed the run, reported by the executor via the
    downward API. Scopes the run's log query to that pod's collected stream
    (ADR-0020); `None` falls back to the console-written stream."""
