# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .task_kind import TaskKind, TaskKindLiteral


@dataclasses.dataclass(kw_only=True)
class PlanTaskDoc(BaseModel):
    """One step of the Plan. Executors and statuses are not here: they change without editing the Plan."""

    key: str
    """`t1`, `t2`…, stable for the life of the Plan."""

    kind: TaskKind

    node: str
    """The node path (`shop/api`) the Task works on."""

    title: str

    depends_on: list[str] | None = None
    """Task keys that must finish first: providers before consumers."""

    items: list[str] | None = None
    """Item keys the Task is about."""

    paths: list[str] | None = None
    """Where the code lives, as globs from the repository root."""


class _PlanTaskDocParamRequired(t.TypedDict):
    key: str
    """`t1`, `t2`…, stable for the life of the Plan."""

    kind: TaskKind | TaskKindLiteral

    node: str
    """The node path (`shop/api`) the Task works on."""

    title: str


class PlanTaskDocParam(_PlanTaskDocParamRequired, total=False):
    """The JSON of :class:`PlanTaskDoc` as a dict, keyed by its JSON names: methods take either."""

    depends_on: list[str]
    """Task keys that must finish first: providers before consumers."""

    items: list[str]
    """Item keys the Task is about."""

    paths: list[str]
    """Where the code lives, as globs from the repository root."""
