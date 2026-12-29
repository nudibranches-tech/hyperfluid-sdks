# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_payload_encoding import KafkaPayloadEncoding


@dataclasses.dataclass(kw_only=True)
class KafkaPayload(BaseModel):
    """A key, a value or a header value, decoded."""

    encoding: KafkaPayloadEncoding

    size_bytes: int
    """The size of the raw payload."""

    json: dict[str, t.Any] | None = None
    """For `json`, `avro`, `protobuf` and `json_schema`."""

    schema_id: int | None = None
    """The registry schema id of a registry-framed payload."""

    text: str | None = None
    """For `utf8`, and the base64 text for `base64`."""
