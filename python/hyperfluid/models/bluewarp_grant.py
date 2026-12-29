# this file is @generated
import typing as t

from ..serialization import StrEnum


class BluewarpGrant(StrEnum):
    """A capability of a Bluewarp session (Bluewarp's grant names). `view`, `control` and the
    clipboard, file, `audio_out`, `audio_in`, `display_resize` and drive grants can be given; `usb`
    is listed and cannot be given yet."""

    VIEW = "view"
    CONTROL = "control"
    CLIPBOARD_TO_HOST = "clipboard_to_host"
    CLIPBOARD_FROM_HOST = "clipboard_from_host"
    FILE_TO_HOST = "file_to_host"
    FILE_FROM_HOST = "file_from_host"
    AUDIO_OUT = "audio_out"
    AUDIO_IN = "audio_in"
    DISPLAY_RESIZE = "display_resize"
    DRIVE_TO_HOST = "drive_to_host"
    DRIVE_FROM_HOST = "drive_from_host"
    USB = "usb"


BluewarpGrantLiteral: t.TypeAlias = t.Literal[
    "view",
    "control",
    "clipboard_to_host",
    "clipboard_from_host",
    "file_to_host",
    "file_from_host",
    "audio_out",
    "audio_in",
    "display_resize",
    "drive_to_host",
    "drive_from_host",
    "usb",
]
"""The values of :class:`BluewarpGrant`, which arguments take as plain strings too."""
