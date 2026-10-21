# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataVerb(StrEnum):
    """A table verb; declaration order is the order verb lists are emitted in."""

    DESCRIBE = "describe"
    SELECT = "select"
    INSERT = "insert"
    UPDATE = "update"
    DELETE = "delete"
    ANNOTATE = "annotate"
    ALTER = "alter"
    CREATE = "create"
    DROP = "drop"


DataVerbLiteral: t.TypeAlias = t.Literal[
    "describe",
    "select",
    "insert",
    "update",
    "delete",
    "annotate",
    "alter",
    "create",
    "drop",
]
"""The values of :class:`DataVerb`, which arguments take as plain strings too."""
