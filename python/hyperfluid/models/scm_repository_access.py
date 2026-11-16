# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_repo_access import ScmRepoAccess


@dataclasses.dataclass(kw_only=True)
class ScmRepositoryAccess(BaseModel):
    """The `ScmRepositoryAccess` object."""

    access: ScmRepoAccess

    dir: str
    """Clone directory, as returned by `GET …/repositories`."""
