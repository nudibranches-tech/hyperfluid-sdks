# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_hf_savepoint_response import FlinkHfSavepointResponse


@dataclasses.dataclass(kw_only=True)
class FlinkHfSavepointsPage(BaseModel):
    """The `FlinkHfSavepointsPage` object."""

    data: list[FlinkHfSavepointResponse]

    limit: int

    page: int

    total: int
