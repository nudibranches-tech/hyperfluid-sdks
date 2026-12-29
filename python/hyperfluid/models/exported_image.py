# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class ExportedImage(BaseModel):
    """One image a workload runs."""

    image: str

    kind: WorkloadKind

    namespace: str

    workload: str

    digest: str | None = None
    """Absent while the cluster has not resolved the image yet."""

    environment: str | None = None
    """The environment's slug; absent for a workload outside any environment."""
