# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaPayloadEncoding(StrEnum):
    """The values of `KafkaPayloadEncoding`; others are kept as received."""

    UTF8 = "utf8"
    JSON = "json"
    AVRO = "avro"
    PROTOBUF = "protobuf"
    JSON_SCHEMA = "json_schema"
    BASE64 = "base64"
    NULL = "null"


KafkaPayloadEncodingLiteral: t.TypeAlias = t.Literal[
    "utf8", "json", "avro", "protobuf", "json_schema", "base64", "null"
]
"""The values of :class:`KafkaPayloadEncoding`, which arguments take as plain strings too."""
