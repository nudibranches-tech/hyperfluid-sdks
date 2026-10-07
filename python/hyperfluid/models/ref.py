# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ref_status import RefStatus


@dataclasses.dataclass(kw_only=True)
class Ref(BaseModel):
    """A reference to a file in a storage bucket
    This reference is created upon scanning a bucket and is used to track the
    status of the file through the pipeline."""

    attempts: int

    created_at: datetime

    key: str

    pipeline_checksum: str

    pipeline_id: UUID

    status: RefStatus

    updated_at: datetime

    error_message: str | None = None

    labels: list[str] | None = None
    """ARN-style metadata accumulated per step for this ref. Append-only.
    Format `hf:pipelines:{kind}[:{qualifier}]::{value}` — see
    `crate::models::labels` for builders. Used by retriable steps to skip
    already-completed work and by routing steps to record produced paths."""

    locked_at: datetime | None = None

    locked_by: UUID | None = None
    """The ID of the pipeline run that locked the reference
    This is used to track the progress of the pipeline run
    If the pipeline run is unhealthy (missed a heartbeat), the reference
    will be unlocked and the pipeline run will be considered failed."""
