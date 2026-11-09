# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateFakerSchemaRequest(BaseModel):
    """The `CreateFakerSchemaRequest` object."""

    description: str

    name: str


class CreateFakerSchemaRequestParam(t.TypedDict):
    """The JSON of :class:`CreateFakerSchemaRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str

    name: str
