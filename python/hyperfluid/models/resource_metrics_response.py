# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metric_panel_dto import MetricPanelDto


@dataclasses.dataclass(kw_only=True)
class ResourceMetricsResponse(BaseModel):
    """The `ResourceMetricsResponse` object."""

    end: int
    """End of the window read, unix seconds."""

    panels: list[MetricPanelDto]

    range: str
    """The preset read (`1h`…), or `custom` for an explicit `from`/`to`."""

    resource_id: str

    resource_type: str

    start: int
    """Start of the window read, unix seconds."""

    step_seconds: int
