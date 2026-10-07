# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SessionWorkspace(BaseModel):
    """The `SessionWorkspace` object."""

    branch: str

    directory: str

    repo: str

    worktree: bool
