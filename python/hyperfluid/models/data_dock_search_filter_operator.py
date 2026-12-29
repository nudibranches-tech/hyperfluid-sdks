# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataDockSearchFilterOperator(StrEnum):
    """How a filter compares a column to its value."""

    CONTAINS = "contains"
    EQUALS = "equals"


DataDockSearchFilterOperatorLiteral: t.TypeAlias = t.Literal["contains", "equals"]
"""The values of :class:`DataDockSearchFilterOperator`, which arguments take as plain strings too."""
