# this file is @generated
import typing as t

from ..serialization import StrEnum


class SessionSharedWith(StrEnum):
    """The values of `SessionSharedWith`; others are kept as received."""

    BROWSER = "browser"
    APP = "app"


SessionSharedWithLiteral: t.TypeAlias = t.Literal["browser", "app"]
"""The values of :class:`SessionSharedWith`, which arguments take as plain strings too."""
