# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bifrost_top_row_dto import BifrostTopRowDto
    from .top_dimension import TopDimension


@dataclasses.dataclass(kw_only=True)
class BifrostTopResponse(BaseModel):
    """The `BifrostTopResponse` object."""

    dimension: TopDimension

    end: int

    range: str
    """The preset read (`1h`…), or `custom` for an explicit `from`/`to`."""

    rows: list[BifrostTopRowDto]

    start: int
