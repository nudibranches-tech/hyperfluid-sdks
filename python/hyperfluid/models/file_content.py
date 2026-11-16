# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileContent(BaseModel):
    """The `FileContent` object."""

    content: str
    """UTF-8 content. Empty for binary, too-large, missing, or non-regular files."""

    editable: bool
    """True when the file may be edited in-browser (regular + UTF-8 + within the
    editable size cap)."""

    hash: str
    """sha256 of the on-disk bytes — the autosave precondition token. Empty when
    the file does not exist."""

    path: str

    size: int
    """File size in bytes (0 when missing)."""

    reason: str | None = None
    """Why the file is view-only / unavailable when `editable` is false:
    `missing` | `directory` | `binary` | `too_large` | `outside_repository`
    (the path resolves outside the clone through a symlink). `None` when
    editable."""
