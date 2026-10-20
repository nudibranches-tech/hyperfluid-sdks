# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .hf_collumn import HfCollumn


@dataclasses.dataclass(kw_only=True)
class HfTable(BaseModel):
    """The `HfTable` object."""

    catalog_name: str

    columns: list[HfCollumn]

    schema_name: str

    table_name: str

    is_view: bool | None = None
    """The relation is a view, not a base table."""
