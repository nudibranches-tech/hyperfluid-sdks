# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class WorkloadRef(BaseModel):
    """A `(namespace, kind, name)` identity for cross-referencing a workload
    without repeating its whole row."""

    kind: WorkloadKind

    name: str

    namespace: str

    harbor_id: UUID | None = None

    harbor_slug: str | None = None

    organization_id: UUID | None = None
