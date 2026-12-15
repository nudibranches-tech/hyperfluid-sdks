# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .layer import Layer


@dataclasses.dataclass(kw_only=True)
class ItemRecord(BaseModel):
    """One row of the index (`yggdrasil_items`, or an edge seen as an item)."""

    hash: str

    key: str

    layer: Layer

    path: str
    """Where it is written, relative to the repository root."""

    title: str
