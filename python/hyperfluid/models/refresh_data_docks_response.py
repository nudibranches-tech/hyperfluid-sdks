# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshDataDocksResponse(BaseModel):
    """The `RefreshDataDocksResponse` object."""

    message: str

    refreshed_count: int

    total_count: int
