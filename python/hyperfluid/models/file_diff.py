# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_file_status import CodeFileStatus
    from .code_unreadable import CodeUnreadable
    from .diff_hunk import DiffHunk


@dataclasses.dataclass(kw_only=True)
class FileDiff(BaseModel):
    """One file of a comparison, line by line."""

    additions: int

    deletions: int

    head: str

    hunks: list[DiffHunk]

    path: str

    status: CodeFileStatus

    base: str | None = None

    unreadable: CodeUnreadable | None = None
