# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ChartEncodings(BaseModel):
    """Maps result-set columns to visual channels. Which fields matter depends on
    the chart type (`stat` reads `value`, `pie` reads `category`+`value`,
    cartesian charts read `x`+`y`)."""

    category: str | None | Unset = UNSET
    """Column holding the slice/category label (pie)."""

    value: str | None | Unset = UNSET
    """Column holding the measure (pie, stat)."""

    x: str | None | Unset = UNSET
    """Column for the x axis (cartesian charts)."""

    y: list[str] | None = None
    """Columns for the y series (cartesian charts, one line/bar per column)."""
