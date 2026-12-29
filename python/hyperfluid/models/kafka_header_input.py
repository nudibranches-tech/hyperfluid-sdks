# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaHeaderInput(BaseModel):
    """The `KafkaHeaderInput` object."""

    key: str

    value: str


class KafkaHeaderInputParam(t.TypedDict):
    """The JSON of :class:`KafkaHeaderInput` as a dict, keyed by its JSON names: methods take either."""

    key: str

    value: str
