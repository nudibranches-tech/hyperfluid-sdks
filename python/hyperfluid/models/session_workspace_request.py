# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workspace_mode import WorkspaceMode


@dataclasses.dataclass(kw_only=True)
class SessionWorkspaceRequest(BaseModel):
    """The `SessionWorkspaceRequest` object."""

    mode: WorkspaceMode

    repo: str

    branch: str | None | Unset = UNSET

    create_worktree: bool | None = None

    worktree: str | None | Unset = UNSET
