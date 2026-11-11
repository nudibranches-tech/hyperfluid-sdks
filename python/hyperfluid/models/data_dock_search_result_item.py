# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DataDockSearchResultItem(BaseModel):
    """The `DataDockSearchResultItem` object."""

    record: t.Any
    """The matching record, narrowed to `return_columns` (`columns` by default)."""

    score: float
    """Fused relevance score (higher = more relevant)."""

    sources: list[str]
    """Which search legs contributed (e.g. ["fts", "vector"])."""
