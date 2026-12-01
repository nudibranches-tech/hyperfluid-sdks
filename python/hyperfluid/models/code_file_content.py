# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeFileContent(BaseModel):
    """The `CodeFileContent` object."""

    content: str
    """The text, or base64 for a binary file."""

    kind: str
    """`text`, `binary`, or `too_large` (over 4 MiB: no content)."""

    path: str

    mime_type: str | None = None
