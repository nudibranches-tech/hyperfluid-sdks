# this file is @generated
import typing as t

from ..serialization import StrEnum


class BudgetWindow(StrEnum):
    """Which period a budget covers: one 2h slot, or the calendar month (D1)."""

    SLOT = "slot"
    MONTH = "month"


BudgetWindowLiteral: t.TypeAlias = t.Literal["slot", "month"]
"""The values of :class:`BudgetWindow`, which arguments take as plain strings too."""
