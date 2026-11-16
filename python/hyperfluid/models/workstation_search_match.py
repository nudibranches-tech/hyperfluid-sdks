# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationSearchMatch(BaseModel):
    """One line that matched."""

    column: int
    """1-based BYTE offset of the first match in the line (git's `--column`);
    the client converts it for display."""

    line: int
    """1-based line number."""

    path: str
    """Repo-relative path of the file."""

    preview: str
    """The line, cut to 300 characters, without its line break."""

    preview_truncated: bool
    """The line was longer than the preview."""
