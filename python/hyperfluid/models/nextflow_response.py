# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .nextflow_run_counts_response import NextflowRunCountsResponse


@dataclasses.dataclass(kw_only=True)
class NextflowResponse(BaseModel):
    """The `NextflowResponse` object."""

    accepts_runs: bool
    """Whether the environment may currently accept a new run: not in
    `Error` phase, and (when known - the CR is only read on the
    single-item paths, never per row on the list) not being deleted."""

    created_at: datetime

    description: str

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    run_counts: NextflowRunCountsResponse

    slug: str

    status: str

    tags: list[str]

    updated_at: datetime

    resolved_runtime_image: str | None = None

    runtime_image: str | None = None

    storage_size: str | None = None

    task_namespace: str | None = None

    work_volume_capacity: str | None = None
