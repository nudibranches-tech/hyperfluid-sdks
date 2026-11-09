# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ChartEncodings(BaseModel):
    """Maps result-set columns to visual channels. Which fields matter depends on
    the chart type (`stat` reads `value`, `pie` reads `category`+`value`,
    cartesian charts read `x`+`y`)."""

    category: str | None = None
    """Column holding the slice/category label (pie)."""

    value: str | None = None
    """Column holding the measure (pie, stat)."""

    x: str | None = None
    """Column for the x axis (cartesian charts)."""

    y: list[str] | None = None
    """Columns for the y series (cartesian charts, one line/bar per column)."""


class ChartEncodingsParam(t.TypedDict, total=False):
    """The JSON of :class:`ChartEncodings` as a dict, keyed by its JSON names: methods take either."""

    category: str | None
    """Column holding the slice/category label (pie)."""

    value: str | None
    """Column holding the measure (pie, stat)."""

    x: str | None
    """Column for the x axis (cartesian charts)."""

    y: list[str]
    """Columns for the y series (cartesian charts, one line/bar per column)."""
