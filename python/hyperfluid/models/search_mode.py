# this file is @generated
import typing as t

from ..serialization import StrEnum


class SearchMode(StrEnum):
    """How to interpret the free-text `search` term (logs explorer)."""

    TEXT = "text"
    REGEX = "regex"


SearchModeLiteral: t.TypeAlias = t.Literal["text", "regex"]
"""The values of :class:`SearchMode`, which arguments take as plain strings too."""
