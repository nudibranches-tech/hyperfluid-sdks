# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeChangedFile(BaseModel):
    """The `CodeChangedFile` object."""

    additions: int

    deletions: int

    path: str

    status: str
    """`added`, `deleted` or `modified`."""
