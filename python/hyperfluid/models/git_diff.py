# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .git_file_status import GitFileStatus


@dataclasses.dataclass(kw_only=True)
class GitDiff(BaseModel):
    """The `GitDiff` object."""

    clean: bool
    """True when the working tree has no changes."""

    diff: str
    """Full `git diff` (unstaged working-tree changes), capped."""

    files: list[GitFileStatus]
