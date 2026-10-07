# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .chart_encodings import ChartEncodings
    from .chart_options import ChartOptions
    from .chart_type import ChartType


@dataclasses.dataclass(kw_only=True)
class WidgetChart(BaseModel):
    """The `WidgetChart` object."""

    chart_type: ChartType

    encodings: ChartEncodings | None = None

    options: ChartOptions | None | Unset = UNSET
