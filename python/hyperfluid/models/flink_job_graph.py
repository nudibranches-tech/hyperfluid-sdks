# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_job_graph_edge import FlinkJobGraphEdge
    from .flink_job_graph_vertex import FlinkJobGraphVertex


@dataclasses.dataclass(kw_only=True)
class FlinkJobGraph(BaseModel):
    """The `FlinkJobGraph` object."""

    edges: list[FlinkJobGraphEdge]

    vertices: list[FlinkJobGraphVertex]
