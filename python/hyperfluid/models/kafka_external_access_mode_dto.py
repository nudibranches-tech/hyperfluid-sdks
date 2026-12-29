# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaExternalAccessModeDto(StrEnum):
    """The values of `KafkaExternalAccessModeDto`; others are kept as received."""

    DISABLED = "disabled"
    GATEWAY = "gateway"


KafkaExternalAccessModeDtoLiteral: t.TypeAlias = t.Literal["disabled", "gateway"]
"""The values of :class:`KafkaExternalAccessModeDto`, which arguments take as plain strings too."""
