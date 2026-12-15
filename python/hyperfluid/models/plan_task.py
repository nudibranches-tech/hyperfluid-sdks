# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .plan_task_status import PlanTaskStatus
    from .task_executor import TaskExecutor


@dataclasses.dataclass(kw_only=True)
class PlanTask(BaseModel):
    """A Task of the current Plan with who does it and where it stands. These change without editing the Plan."""

    executor: TaskExecutor

    id: UUID
    """The row that holds the executor and the status."""

    key: str

    status: PlanTaskStatus
