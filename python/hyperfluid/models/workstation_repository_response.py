# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationRepositoryResponse(BaseModel):
    """One repository of a workstation, as the console shows it."""

    dir: str
    """Directory the repo is cloned into, relative to `/workspace`. This is the
    value to pass as the `repo` parameter on the git and file endpoints."""

    is_primary: bool

    provider: str

    repo_ref: str

    url: str

    id: UUID | None = None
    """`null` for the primary repository: it has no row of its own and cannot be
    removed (it is the workstation's identity, fixed at create time)."""
