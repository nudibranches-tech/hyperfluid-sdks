# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaSchemaType(StrEnum):
    """The schema languages, lowercase on this API (the registry's own spelling is uppercase)."""

    AVRO = "avro"
    PROTOBUF = "protobuf"
    JSON = "json"


KafkaSchemaTypeLiteral: t.TypeAlias = t.Literal["avro", "protobuf", "json"]
"""The values of :class:`KafkaSchemaType`, which arguments take as plain strings too."""
