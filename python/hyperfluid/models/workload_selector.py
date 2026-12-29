# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_kind import WorkloadKind, WorkloadKindLiteral


@dataclasses.dataclass(kw_only=True)
class WorkloadSelector(BaseModel):
    """One workload of an environment, as the workload list names it."""

    kind: WorkloadKind

    name: str

    namespace: str


class WorkloadSelectorParam(t.TypedDict):
    """The JSON of :class:`WorkloadSelector` as a dict, keyed by its JSON names: methods take either."""

    kind: WorkloadKind | WorkloadKindLiteral

    name: str

    namespace: str
