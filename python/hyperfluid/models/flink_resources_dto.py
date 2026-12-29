# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkResourcesDto(BaseModel):
    """CPU and memory of one pod, as Kubernetes quantities (`500m`, `2`, `2048Mi`, `4Gi`)."""

    cpu: str

    memory: str


class FlinkResourcesDtoParam(t.TypedDict):
    """The JSON of :class:`FlinkResourcesDto` as a dict, keyed by its JSON names: methods take either."""

    cpu: str

    memory: str
