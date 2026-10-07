# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DeleteDirectoryResponse(BaseModel):
    """The `DeleteDirectoryResponse` object."""

    deleted: int
    """Number of secrets deleted under the prefix."""
