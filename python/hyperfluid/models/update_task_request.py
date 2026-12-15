# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .plan_task_status import PlanTaskStatus, PlanTaskStatusLiteral
    from .task_executor import TaskExecutor, TaskExecutorParam


@dataclasses.dataclass(kw_only=True)
class UpdateTaskRequest(BaseModel):
    """Reassigns or moves a Task: not an edit of the Plan, so no approval is voided."""

    executor: TaskExecutor | TaskExecutorParam | None | Unset = UNSET

    status: PlanTaskStatus | PlanTaskStatusLiteral | None | Unset = UNSET


class UpdateTaskRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateTaskRequest` as a dict, keyed by its JSON names: methods take either."""

    executor: TaskExecutor | TaskExecutorParam | None

    status: PlanTaskStatus | PlanTaskStatusLiteral | None
