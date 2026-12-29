# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kafka_header_input import KafkaHeaderInput, KafkaHeaderInputParam
    from .kafka_value_encoding import KafkaValueEncoding, KafkaValueEncodingLiteral


@dataclasses.dataclass(kw_only=True)
class ProduceKafkaMessageRequest(BaseModel):
    """The `ProduceKafkaMessageRequest` object."""

    value: str
    """At most 1 MiB once decoded."""

    value_encoding: KafkaValueEncoding | KafkaValueEncodingLiteral

    headers: t.Sequence[KafkaHeaderInput | KafkaHeaderInputParam] | None = None

    key: str | None | Unset = UNSET
    """Produced as UTF-8."""

    partition: int | None | Unset = UNSET
    """Absent: the broker's partitioner picks."""


class _ProduceKafkaMessageRequestParamRequired(t.TypedDict):
    value: str
    """At most 1 MiB once decoded."""

    value_encoding: KafkaValueEncoding | KafkaValueEncodingLiteral


class ProduceKafkaMessageRequestParam(
    _ProduceKafkaMessageRequestParamRequired, total=False
):
    """The JSON of :class:`ProduceKafkaMessageRequest` as a dict, keyed by its JSON names: methods take either."""

    headers: t.Sequence[KafkaHeaderInput | KafkaHeaderInputParam]

    key: str | None
    """Produced as UTF-8."""

    partition: int | None
    """Absent: the broker's partitioner picks."""
