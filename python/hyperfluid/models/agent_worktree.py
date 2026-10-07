# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AgentWorktree(BaseModel):
    """The `AgentWorktree` object."""

    branch: str

    is_main: bool

    path: str
