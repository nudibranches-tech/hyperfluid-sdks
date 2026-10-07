# this file is @generated
import typing as t

from ..serialization import StrEnum


class TableHealthFindingKind(StrEnum):
    """The kinds of trouble a layout measurement can reveal."""

    SMALL_FILES = "small_files"
    DELETE_DEBT = "delete_debt"
    HISTORY_BLOAT = "history_bloat"


TableHealthFindingKindLiteral: t.TypeAlias = t.Literal[
    "small_files", "delete_debt", "history_bloat"
]
"""The values of :class:`TableHealthFindingKind`, which arguments take as plain strings too."""
