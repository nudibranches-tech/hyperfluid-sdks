# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeVariableDto(BaseModel):
    """The `CodeVariableDto` object."""

    name: str

    value: str


class CodeVariableDtoParam(t.TypedDict):
    """The JSON of :class:`CodeVariableDto` as a dict, keyed by its JSON names: methods take either."""

    name: str

    value: str
