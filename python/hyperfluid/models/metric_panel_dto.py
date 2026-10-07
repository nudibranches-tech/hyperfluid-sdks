# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metric_series_dto import MetricSeriesDto
    from .panel_kind import PanelKind
    from .unit import Unit


@dataclasses.dataclass(kw_only=True)
class MetricPanelDto(BaseModel):
    """The `MetricPanelDto` object."""

    id: str

    kind: PanelKind

    series: list[MetricSeriesDto]

    title: str

    unit: Unit
