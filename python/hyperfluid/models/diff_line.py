# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .diff_line_kind import DiffLineKind


@dataclasses.dataclass(kw_only=True)
class DiffLine(BaseModel):
    """One line of a diff, with its number on each side it is on."""

    kind: DiffLineKind

    text: str
    """Without its line ending."""

    new_line: int | None = None

    old_line: int | None = None
