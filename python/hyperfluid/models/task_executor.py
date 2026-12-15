# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .executor_kind import ExecutorKind, ExecutorKindLiteral


@dataclasses.dataclass(kw_only=True)
class TaskExecutor(BaseModel):
    """Who does a Task: the AI, or a named person."""

    kind: ExecutorKind

    user_id: UUID | None = None


class _TaskExecutorParamRequired(t.TypedDict):
    kind: ExecutorKind | ExecutorKindLiteral


class TaskExecutorParam(_TaskExecutorParamRequired, total=False):
    """The JSON of :class:`TaskExecutor` as a dict, keyed by its JSON names: methods take either."""

    user_id: UUID | None
