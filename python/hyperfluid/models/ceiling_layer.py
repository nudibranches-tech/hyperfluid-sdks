# this file is @generated
import typing as t

from ..serialization import StrEnum


class CeilingLayer(StrEnum):
    """The layer that refuses a right or a limit above the ceiling."""

    INSTALL = "install"
    PLATFORM = "platform"


CeilingLayerLiteral: t.TypeAlias = t.Literal["install", "platform"]
"""The values of :class:`CeilingLayer`, which arguments take as plain strings too."""
