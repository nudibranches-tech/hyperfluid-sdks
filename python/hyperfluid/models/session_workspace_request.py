# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workspace_mode import WorkspaceMode, WorkspaceModeLiteral


@dataclasses.dataclass(kw_only=True)
class SessionWorkspaceRequest(BaseModel):
    """The `SessionWorkspaceRequest` object."""

    mode: WorkspaceMode | WorkspaceModeLiteral

    repo: str

    branch: str | None | Unset = UNSET

    create_worktree: bool | None = None

    worktree: str | None | Unset = UNSET


class _SessionWorkspaceRequestParamRequired(t.TypedDict):
    mode: WorkspaceMode | WorkspaceModeLiteral

    repo: str


class SessionWorkspaceRequestParam(_SessionWorkspaceRequestParamRequired, total=False):
    """The JSON of :class:`SessionWorkspaceRequest` as a dict, keyed by its JSON names: methods take either."""

    branch: str | None

    create_worktree: bool

    worktree: str | None
