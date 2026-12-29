# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaReference(BaseModel):
    """A schema this one is built on."""

    name: str

    subject: str

    version: int


class KafkaSchemaReferenceParam(t.TypedDict):
    """The JSON of :class:`KafkaSchemaReference` as a dict, keyed by its JSON names: methods take either."""

    name: str

    subject: str

    version: int
