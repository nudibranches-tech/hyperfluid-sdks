# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_unreadable import CodeUnreadable


@dataclasses.dataclass(kw_only=True)
class CodeFile(BaseModel):
    """One file of a product at a commit."""

    blob_sha: str

    path: str

    rev: str

    size: int

    content: str | None = None
    """Absent when `unreadable` says why."""

    unreadable: CodeUnreadable | None = None
