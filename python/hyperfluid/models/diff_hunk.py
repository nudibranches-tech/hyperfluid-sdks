# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .diff_line import DiffLine


@dataclasses.dataclass(kw_only=True)
class DiffHunk(BaseModel):
    """A run of changed lines with their context."""

    lines: list[DiffLine]

    new_lines: int

    new_start: int

    old_lines: int

    old_start: int
    """The first line of the hunk on each side, from 1 (0 when that side is empty)."""
