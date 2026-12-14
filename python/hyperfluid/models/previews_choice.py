# this file is @generated
import typing as t

from ..serialization import StrEnum


class PreviewsChoice(StrEnum):
    """`previews:` of an attached resource: what a Spec says its Previews get of it."""

    SHARED = "shared"


PreviewsChoiceLiteral: t.TypeAlias = t.Literal["shared"]
"""The values of :class:`PreviewsChoice`, which arguments take as plain strings too."""
