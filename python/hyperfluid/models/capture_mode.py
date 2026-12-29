# this file is @generated
import typing as t

from ..serialization import StrEnum


class CaptureMode(StrEnum):
    """What a capture renders: the Screens of the Spec, or the pages a crawl from `/` finds."""

    SCREENS = "screens"
    DISCOVER = "discover"


CaptureModeLiteral: t.TypeAlias = t.Literal["screens", "discover"]
"""The values of :class:`CaptureMode`, which arguments take as plain strings too."""
