# this file is @generated
import typing as t

from ..serialization import StrEnum


class ChannelState(StrEnum):
    """Why a direction is or is not open in a session (the mint answer's
    `channels` summary): the first layer that says no."""

    ALLOWED = "allowed"
    OFF_BY_ORGANIZATION = "off_by_organization"
    OFF_BY_PLATFORM = "off_by_platform"
    OFF_ON_THIS_DESKTOP = "off_on_this_desktop"
    NOT_ON_THIS_DESKTOP = "not_on_this_desktop"
    OFF_WHILE_RECORDING = "off_while_recording"
    NEXT_SESSION = "next_session"


ChannelStateLiteral: t.TypeAlias = t.Literal[
    "allowed",
    "off_by_organization",
    "off_by_platform",
    "off_on_this_desktop",
    "not_on_this_desktop",
    "off_while_recording",
    "next_session",
]
"""The values of :class:`ChannelState`, which arguments take as plain strings too."""
