# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeFileEntry(BaseModel):
    """The `CodeFileEntry` object."""

    ignored: bool
    """Ignored by the repository's `.gitignore`."""

    is_dir: bool

    name: str

    path: str
