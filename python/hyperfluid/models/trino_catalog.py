# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_schema import TrinoSchema


@dataclasses.dataclass(kw_only=True)
class TrinoCatalog(BaseModel):
    """The `TrinoCatalog` object."""

    catalog_name: str

    schemas: list[TrinoSchema]
