# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataDockStatus(StrEnum):
    """The values of `DataDockStatus`; others are kept as received."""

    OFFLINE = "Offline"
    ONLINE = "Online"
    PENDING = "Pending"
    SLEEPING = "Sleeping"
    DELETING = "Deleting"
    CHECKING = "Checking"


DataDockStatusLiteral: t.TypeAlias = t.Literal[
    "Offline", "Online", "Pending", "Sleeping", "Deleting", "Checking"
]
"""The values of :class:`DataDockStatus`, which arguments take as plain strings too."""
