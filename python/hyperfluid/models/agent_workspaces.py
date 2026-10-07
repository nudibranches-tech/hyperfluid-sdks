# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .agent_worktree import AgentWorktree


@dataclasses.dataclass(kw_only=True)
class AgentWorkspaces(BaseModel):
    """The `AgentWorkspaces` object."""

    branches: list[str]

    current_branch: str

    worktrees: list[AgentWorktree]
