# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GitFileStatus(BaseModel):
    """The `GitFileStatus` object."""

    path: str
    """Repo-relative path."""

    status: str
    """Two-char porcelain status (e.g. " M", "A ", "??")."""
