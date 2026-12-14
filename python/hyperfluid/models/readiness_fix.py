# this file is @generated
import typing as t

from ..serialization import StrEnum


class ReadinessFix(StrEnum):
    """Where what is missing gets fixed, for the person who may."""

    SETTINGS = "settings"
    SOURCE_CONTROL = "source_control"


ReadinessFixLiteral: t.TypeAlias = t.Literal["settings", "source_control"]
"""The values of :class:`ReadinessFix`, which arguments take as plain strings too."""
