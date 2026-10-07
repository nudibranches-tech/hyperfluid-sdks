# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConfigurationModel(StrEnum):
    """The values of `ConfigurationModel`; others are kept as received."""

    STANDALONE = "standalone"
    HIGH_AVAILABILITY = "high-availability"


ConfigurationModelLiteral: t.TypeAlias = t.Literal["standalone", "high-availability"]
"""The values of :class:`ConfigurationModel`, which arguments take as plain strings too."""
