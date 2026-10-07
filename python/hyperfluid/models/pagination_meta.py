# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PaginationMeta(BaseModel):
    """The `PaginationMeta` object."""

    current_page: int

    first_page: int

    first_page_url: str

    last_page: int

    last_page_url: str

    next_page: int

    per_page: int

    total: int

    next_page_url: str | None = None

    previous_page_url: str | None = None
