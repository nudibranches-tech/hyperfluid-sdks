# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataNoteCode(StrEnum):
    """The values of `DataNoteCode`; others are kept as received."""

    FIELD_ADDED = "field_added"
    FIELD_ADDED_REQUIRED = "field_added_required"
    FIELD_REMOVED = "field_removed"
    ENTITY_ADDED = "entity_added"
    ENTITY_REMOVED = "entity_removed"
    STATE_REMOVED = "state_removed"
    APP_MISSING = "app_missing"
    WILL_RESET = "will_reset"


DataNoteCodeLiteral: t.TypeAlias = t.Literal[
    "field_added",
    "field_added_required",
    "field_removed",
    "entity_added",
    "entity_removed",
    "state_removed",
    "app_missing",
    "will_reset",
]
"""The values of :class:`DataNoteCode`, which arguments take as plain strings too."""
