# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_commit import CodeCommit
    from .code_file_change import CodeFileChange


@dataclasses.dataclass(kw_only=True)
class CodeCompare(BaseModel):
    """What `head` brings over `base` in a product's directory: its commits and the files they change."""

    ahead: int
    """Commits of `head` that `base` lacks."""

    behind: int
    """Commits of `base` that `head` lacks."""

    commits: list[CodeCommit]
    """The newest first."""

    files: list[CodeFileChange]
    """The files under the product's directory, in path order."""

    head: str

    root: str
    """The product's directory in the repository; empty at its root."""

    base: str | None = None
    """The commit compared from; `None` for a repository's first commit, which has no parent."""
