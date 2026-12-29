# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .incomplete_reason import IncompleteReason
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class IncompleteImage(BaseModel):
    """An image whose entries may miss vulnerabilities."""

    image: str

    kind: WorkloadKind

    namespace: str

    workload: str

    reasons: list[IncompleteReason]
    """At least one."""

    digest: str | None = None
    """Absent while the cluster has not resolved the image yet."""

    environment: str | None = None
    """The environment's slug; absent for a workload outside any environment."""
