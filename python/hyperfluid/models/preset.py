# this file is @generated
import typing as t

from ..serialization import StrEnum


class Preset(StrEnum):
    """The two presets of a catalog: they choose its default approval rules and release mode."""

    ORGANISATION = "organisation"
    SOLO = "solo"


PresetLiteral: t.TypeAlias = t.Literal["organisation", "solo"]
"""The values of :class:`Preset`, which arguments take as plain strings too."""
