# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_job_tasks_dto import FlinkJobTasksDto


@dataclasses.dataclass(kw_only=True)
class FlinkJobResponse(BaseModel):
    """The deployment's current job: the live one, else the most recently changed."""

    job_id: str

    name: str

    state: str
    """The Flink job status (`RUNNING`, `FAILED`, ...), or `UNKNOWN`."""

    tasks: FlinkJobTasksDto

    duration_ms: int | None = None

    end_time: datetime | None = None

    start_time: datetime | None = None
