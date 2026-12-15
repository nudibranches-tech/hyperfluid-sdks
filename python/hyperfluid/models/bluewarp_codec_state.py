# this file is @generated
import typing as t

from ..serialization import StrEnum


class BluewarpCodecState(StrEnum):
    """The host's video encoder."""

    AVAILABLE = "available"
    UNAVAILABLE = "unavailable"
    LOADING = "loading"


BluewarpCodecStateLiteral: t.TypeAlias = t.Literal[
    "available", "unavailable", "loading"
]
"""The values of :class:`BluewarpCodecState`, which arguments take as plain strings too."""
