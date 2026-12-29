# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaSizePresetDto(StrEnum):
    """A sizing preset: brokers, replication, storage and resources chosen together."""

    DEV = "dev"
    STANDARD = "standard"
    HA = "ha"


KafkaSizePresetDtoLiteral: t.TypeAlias = t.Literal["dev", "standard", "ha"]
"""The values of :class:`KafkaSizePresetDto`, which arguments take as plain strings too."""
