# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogoMediaType(StrEnum):
    """The values of `LogoMediaType`; others are kept as received."""

    IMAGE_SVG_PLUS_XML = "image/svg+xml"
    IMAGE_PNG = "image/png"


LogoMediaTypeLiteral: t.TypeAlias = t.Literal["image/svg+xml", "image/png"]
"""The values of :class:`LogoMediaType`, which arguments take as plain strings too."""
