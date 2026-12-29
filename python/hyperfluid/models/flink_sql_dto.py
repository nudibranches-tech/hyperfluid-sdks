# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkSqlDto(BaseModel):
    """A SQL script, at most 64 KiB, run by the platform's SQL runner."""

    script: str


class FlinkSqlDtoParam(t.TypedDict):
    """The JSON of :class:`FlinkSqlDto` as a dict, keyed by its JSON names: methods take either."""

    script: str
