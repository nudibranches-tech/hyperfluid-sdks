# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeCommandOutput(BaseModel):
    """The `CodeCommandOutput` object."""

    cursor: int
    """Where the next read starts."""

    output: str
    """What the command printed, standard output and errors together."""

    skipped: bool
    """More was printed than one read returns: `output` is its last 64 KiB, and
    does not follow the previous read."""
