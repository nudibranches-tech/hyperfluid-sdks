# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_reference import KafkaSchemaReference
    from .kafka_schema_type import KafkaSchemaType


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaResponse(BaseModel):
    """The `KafkaSchemaResponse` object."""

    id: int

    references: list[KafkaSchemaReference]

    schema: str

    schema_type: KafkaSchemaType

    subject: str

    version: int
