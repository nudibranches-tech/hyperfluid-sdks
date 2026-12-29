# this file is @generated
import typing as t

from ..serialization import StrEnum


class ChannelFamily(StrEnum):
    """A family of session channels, by the name the host and the platform use
    (`status.read.channels`, `status.desktop.bluewarp.channels`)."""

    CLIPBOARD = "clipboard"
    FILE = "file"
    AUDIO = "audio"
    MICROPHONE = "microphone"
    DISPLAY = "display"
    DRIVE = "drive"


ChannelFamilyLiteral: t.TypeAlias = t.Literal[
    "clipboard", "file", "audio", "microphone", "display", "drive"
]
"""The values of :class:`ChannelFamily`, which arguments take as plain strings too."""
