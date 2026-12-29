# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowRunDetailResponse(BaseModel):
    """A run, with the parameters it was launched with and its latest state."""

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
    """Delete intermediate work files on success."""

    exit_code: int | None = None

    finished_at: datetime | None = None

    head_job: str | None = None
    """Head Job name."""

    launch_root: str | None = None
    """Root of the resume chain: the run whose launch directory this run uses."""

    launched_by: str | None = None

    message: str | None = None

    params: str | None = None
    """Pipeline parameters as a JSON object."""

    resume_from: str | None = None

    revision: str | None = None

    session_id: str | None = None

    started_at: datetime | None = None

    timeout_minutes: int | None = None
    """Longest time the run may take, in minutes."""
