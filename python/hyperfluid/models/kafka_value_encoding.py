# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaValueEncoding(StrEnum):
    """The values of `KafkaValueEncoding`; others are kept as received."""

    UTF8 = "utf8"
    JSON = "json"
    BASE64 = "base64"


KafkaValueEncodingLiteral: t.TypeAlias = t.Literal["utf8", "json", "base64"]
"""The values of :class:`KafkaValueEncoding`, which arguments take as plain strings too."""
