# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_changed_file import CodeChangedFile


@dataclasses.dataclass(kw_only=True)
class CodeChanges(BaseModel):
    """The working branch against the base it started from, uncommitted work
    included."""

    diff: str
    """Unified diff of every file, capped by opencode."""

    files: list[CodeChangedFile]
