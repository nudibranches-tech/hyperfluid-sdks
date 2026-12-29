# this file is @generated
import typing as t

from ..serialization import StrEnum


class SpendWindow(StrEnum):
    """What a ceiling is measured over."""

    ROLLING4H = "rolling4h"
    DAILY = "daily"
    WEEKLY = "weekly"
    MONTHLY = "monthly"


SpendWindowLiteral: t.TypeAlias = t.Literal["rolling4h", "daily", "weekly", "monthly"]
"""The values of :class:`SpendWindow`, which arguments take as plain strings too."""
