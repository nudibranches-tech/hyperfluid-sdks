# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkAutoscalerDto(BaseModel):
    """The `FlinkAutoscalerDto` object."""

    max_parallelism: int

    min_parallelism: int | None = None

    target_utilization_percent: int | None = None


class _FlinkAutoscalerDtoParamRequired(t.TypedDict):
    max_parallelism: int


class FlinkAutoscalerDtoParam(_FlinkAutoscalerDtoParamRequired, total=False):
    """The JSON of :class:`FlinkAutoscalerDto` as a dict, keyed by its JSON names: methods take either."""

    min_parallelism: int | None

    target_utilization_percent: int | None
