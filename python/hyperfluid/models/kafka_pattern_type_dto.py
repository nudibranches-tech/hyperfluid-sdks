# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaPatternTypeDto(StrEnum):
    """The values of `KafkaPatternTypeDto`; others are kept as received."""

    LITERAL = "literal"
    PREFIXED = "prefixed"


KafkaPatternTypeDtoLiteral: t.TypeAlias = t.Literal["literal", "prefixed"]
"""The values of :class:`KafkaPatternTypeDto`, which arguments take as plain strings too."""
