# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_repository_response import WorkstationRepositoryResponse


@dataclasses.dataclass(kw_only=True)
class AddWorkstationRepositoryResponse(BaseModel):
    """Result of adding a repository to a workstation."""

    cloned: bool
    """Whether the repository was cloned into the running pod straight away.
    `false` means the workstation was not running (or the clone failed, e.g.
    egress down) — the declared state is saved either way and the entrypoint
    clones it on the pod's next start."""

    repository: WorkstationRepositoryResponse

    message: str | None = None
    """Clone failure detail when `cloned` is false and the pod was reachable."""
