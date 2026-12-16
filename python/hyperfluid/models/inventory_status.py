# this file is @generated
import typing as t

from ..serialization import StrEnum


class InventoryStatus(StrEnum):
    """The five states every product's own phase words fold into
    (`inventory_status` in the database)."""

    RUNNING = "running"
    IN_PROGRESS = "in_progress"
    FAILING = "failing"
    STOPPED = "stopped"
    UNKNOWN = "unknown"


InventoryStatusLiteral: t.TypeAlias = t.Literal[
    "running", "in_progress", "failing", "stopped", "unknown"
]
"""The values of :class:`InventoryStatus`, which arguments take as plain strings too."""
