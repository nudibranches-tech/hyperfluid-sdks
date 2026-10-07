# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowRunDetailResponse(BaseModel):
    """A run's DB row plus the fields only the CR carries: the spec's
    pipeline-execution parameters (never mirrored to the DB) and the status
    fields the operator writes as the head progresses (read straight off the
    CR here for the freshest value, ahead of the internal API's next call)."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    name: str

    nextflow_id: UUID

    organization_id: UUID

    pipeline: str

    profiles: list[str]

    status: str

    updated_at: datetime

    cleanup: bool | None = None
    """Delete intermediate work files on success (CR-only)."""

    exit_code: int | None = None

    finished_at: datetime | None = None

    head_job: str | None = None
    """Head Job name."""

    launch_root: str | None = None
    """Root of the resume chain: the run whose launch directory this run uses."""

    launched_by: str | None = None

    message: str | None = None

    params: str | None = None
    """Pipeline parameters as a JSON object (CR-only, not mirrored to the DB)."""

    resume_from: str | None = None

    revision: str | None = None

    session_id: str | None = None

    started_at: datetime | None = None

    timeout_minutes: int | None = None
    """Wall-clock ceiling of the head, in minutes (CR-only)."""
