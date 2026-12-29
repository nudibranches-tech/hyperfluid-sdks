# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_reference import KafkaSchemaReference, KafkaSchemaReferenceParam
    from .kafka_schema_type import KafkaSchemaType, KafkaSchemaTypeLiteral


@dataclasses.dataclass(kw_only=True)
class RegisterKafkaSchemaRequest(BaseModel):
    """The `RegisterKafkaSchemaRequest` object."""

    schema: str

    schema_type: KafkaSchemaType | KafkaSchemaTypeLiteral

    references: t.Sequence[KafkaSchemaReference | KafkaSchemaReferenceParam] | None = (
        None
    )


class _RegisterKafkaSchemaRequestParamRequired(t.TypedDict):
    schema: str

    schema_type: KafkaSchemaType | KafkaSchemaTypeLiteral


class RegisterKafkaSchemaRequestParam(
    _RegisterKafkaSchemaRequestParamRequired, total=False
):
    """The JSON of :class:`RegisterKafkaSchemaRequest` as a dict, keyed by its JSON names: methods take either."""

    references: t.Sequence[KafkaSchemaReference | KafkaSchemaReferenceParam]
