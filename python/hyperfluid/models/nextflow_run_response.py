# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowRunResponse(BaseModel):
    """The `NextflowRunResponse` object."""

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

    exit_code: int | None = None

    finished_at: datetime | None = None

    launched_by: str | None = None

    message: str | None = None

    resume_from: str | None = None

    revision: str | None = None

    session_id: str | None = None

    started_at: datetime | None = None
