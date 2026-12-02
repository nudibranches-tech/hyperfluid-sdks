# this file is @generated
import typing as t

from ..serialization import StrEnum


class ContainerAppArgocdState(StrEnum):
    """The values of `ContainerAppArgocdState`; others are kept as received."""

    NOT_TRACKED = "not_tracked"
    TRACKED = "tracked"
    UNRESOLVED = "unresolved"


ContainerAppArgocdStateLiteral: t.TypeAlias = t.Literal[
    "not_tracked", "tracked", "unresolved"
]
"""The values of :class:`ContainerAppArgocdState`, which arguments take as plain strings too."""
