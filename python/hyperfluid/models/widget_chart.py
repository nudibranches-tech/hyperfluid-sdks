# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .chart_encodings import ChartEncodings, ChartEncodingsParam
    from .chart_options import ChartOptions, ChartOptionsParam
    from .chart_type import ChartType, ChartTypeLiteral


@dataclasses.dataclass(kw_only=True)
class WidgetChart(BaseModel):
    """The `WidgetChart` object."""

    chart_type: ChartType

    encodings: ChartEncodings | None = None

    options: ChartOptions | None = None


class _WidgetChartParamRequired(t.TypedDict):
    chart_type: ChartType | ChartTypeLiteral


class WidgetChartParam(_WidgetChartParamRequired, total=False):
    """The JSON of :class:`WidgetChart` as a dict, keyed by its JSON names: methods take either."""

    encodings: ChartEncodings | ChartEncodingsParam

    options: ChartOptions | ChartOptionsParam | None
