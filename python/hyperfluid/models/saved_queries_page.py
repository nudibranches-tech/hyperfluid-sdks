# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .saved_query import SavedQuery


@dataclasses.dataclass(kw_only=True)
class SavedQueriesPage(BaseModel):
    """One page of `GET /api/v1/tiny-query/queries`.

    Shape mirrors `PipelinesPage` (`data`/`total`/`page`/`limit`) — same
    pagination contract, different resource."""

    data: list[SavedQuery]

    limit: int
    """Page size actually served."""

    page: int
    """Zero-based page index actually served."""

    total: int
    """Total rows matching the filters, ignoring `page`/`limit` — for the
    caller to compute page count."""
