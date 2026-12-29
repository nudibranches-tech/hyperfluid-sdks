# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkSqlColumnDto(BaseModel):
    """The `FlinkSqlColumnDto` object."""

    data_type: str
    """The column's SQL type (`INT`, `VARCHAR(2147483647)`, ...)."""

    name: str
