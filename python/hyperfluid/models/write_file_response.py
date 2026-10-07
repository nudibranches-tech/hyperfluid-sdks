# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WriteFileResponse(BaseModel):
    """The `WriteFileResponse` object."""

    hash: str
    """sha256 of the freshly written bytes — the client adopts it as its new
    precondition token."""
