# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationFile(BaseModel):
    """One repo file surfaced by the read-only file finder. `path` is repo-relative
    (the shape opencode's `/find/file` returns); `name` is the basename, derived
    here so the frontend doesn't have to split paths."""

    name: str
    """Basename, e.g. `main.rs`."""

    path: str
    """Repo-relative path, e.g. `src/main.rs`."""
