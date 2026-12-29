# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaDecodeMode(StrEnum):
    """How the payloads of a read are decoded."""

    AUTO = "auto"
    UTF8 = "utf8"
    JSON = "json"
    SCHEMA_REGISTRY = "schema_registry"
    BASE64 = "base64"


KafkaDecodeModeLiteral: t.TypeAlias = t.Literal[
    "auto", "utf8", "json", "schema_registry", "base64"
]
"""The values of :class:`KafkaDecodeMode`, which arguments take as plain strings too."""
