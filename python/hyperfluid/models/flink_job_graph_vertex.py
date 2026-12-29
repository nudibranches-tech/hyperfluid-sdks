# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkJobGraphVertex(BaseModel):
    """The `FlinkJobGraphVertex` object."""

    id: str

    name: str

    parallelism: int

    records_in: int

    records_out: int

    status: str

    backpressure: str | None = None
    """`ok`, `low` or `high`; absent while Flink has not sampled the vertex."""
