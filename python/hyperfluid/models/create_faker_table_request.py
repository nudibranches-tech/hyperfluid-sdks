# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateFakerTableRequest(BaseModel):
    """The `CreateFakerTableRequest` object."""

    name: str

    sql_request: str


class CreateFakerTableRequestParam(t.TypedDict):
    """The JSON of :class:`CreateFakerTableRequest` as a dict, keyed by its JSON names: methods take either."""

    name: str

    sql_request: str
