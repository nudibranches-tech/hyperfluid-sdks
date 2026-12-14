# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_change import DataChange, DataChangeParam
    from .plan_edge import PlanEdge, PlanEdgeParam
    from .plan_task_doc import PlanTaskDoc, PlanTaskDocParam
    from .touched import Touched, TouchedParam


@dataclasses.dataclass(kw_only=True)
class PlanDoc(BaseModel):
    """The hashed Plan."""

    change_slug: str

    data: list[DataChange]

    edges: list[PlanEdge]

    tasks: list[PlanTaskDoc]

    touched: list[Touched]

    v: int


class PlanDocParam(t.TypedDict):
    """The JSON of :class:`PlanDoc` as a dict, keyed by its JSON names: methods take either."""

    change_slug: str

    data: t.Sequence[DataChange | DataChangeParam]

    edges: t.Sequence[PlanEdge | PlanEdgeParam]

    tasks: t.Sequence[PlanTaskDoc | PlanTaskDocParam]

    touched: t.Sequence[Touched | TouchedParam]

    v: int
