# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstallMedia(StrEnum):
    """Whether an installer VM still has its installation media."""

    ATTACHED = "Attached"
    REMOVED = "Removed"


InstallMediaLiteral: t.TypeAlias = t.Literal["Attached", "Removed"]
"""The values of :class:`InstallMedia`, which arguments take as plain strings too."""
