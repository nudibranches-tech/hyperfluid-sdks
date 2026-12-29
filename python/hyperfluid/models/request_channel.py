# this file is @generated
import typing as t

from ..serialization import StrEnum


class RequestChannel(StrEnum):
    """How a request reached the API."""

    CONSOLE = "console"
    CLI = "cli"
    LINK = "link"


RequestChannelLiteral: t.TypeAlias = t.Literal["console", "cli", "link"]
"""The values of :class:`RequestChannel`, which arguments take as plain strings too."""
