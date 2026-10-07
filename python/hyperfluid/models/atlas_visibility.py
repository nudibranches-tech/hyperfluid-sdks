# this file is @generated
import typing as t

from ..serialization import StrEnum


class AtlasVisibility(StrEnum):
    """The values of `AtlasVisibility`; others are kept as received."""

    PRIVATE = "private"
    ORGANIZATION = "organization"


AtlasVisibilityLiteral: t.TypeAlias = t.Literal["private", "organization"]
"""The values of :class:`AtlasVisibility`, which arguments take as plain strings too."""
