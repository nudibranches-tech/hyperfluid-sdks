# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_search_result import AtlasSearchResult


@dataclasses.dataclass(kw_only=True)
class AtlasSearchResponse(BaseModel):
    """The `AtlasSearchResponse` object."""

    organization_content_available: bool
    """False when organization procedures could not be loaded; official results remain usable."""

    query: str

    results: list[AtlasSearchResult]

    total: int
