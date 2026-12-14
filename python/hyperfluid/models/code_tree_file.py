# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeTreeFile(BaseModel):
    """A file of a listing."""

    path: str
    """From the repository root."""

    size: int
