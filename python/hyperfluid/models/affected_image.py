# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class AffectedImage(BaseModel):
    """An image a vulnerability was found in."""

    image: str

    kind: WorkloadKind

    namespace: str

    workload: str

    targets: list[str]
    """Where in the image the package was found: a lockfile, a binary or the
    operating system layer."""

    digest: str | None = None
    """Absent while the cluster has not resolved the image yet."""

    environment: str | None = None
    """The environment's slug; absent for a workload outside any environment."""
