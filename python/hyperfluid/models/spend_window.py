# this file is @generated
import typing as t

from ..serialization import StrEnum


class SpendWindow(StrEnum):
    """What a ceiling is measured over.

    Three of the four are rolling. A calendar window lets a caller spend its
    whole day in the last minute of one and again in the first minute of the
    next, which is exactly the burst a ceiling exists to prevent. `Monthly` is
    the calendar month anyway, because that is what an invoice is and a monthly
    ceiling that straddles two invoices explains nothing to the person reading
    them."""

    ROLLING4H = "rolling4h"
    DAILY = "daily"
    WEEKLY = "weekly"
    MONTHLY = "monthly"


SpendWindowLiteral: t.TypeAlias = t.Literal["rolling4h", "daily", "weekly", "monthly"]
"""The values of :class:`SpendWindow`, which arguments take as plain strings too."""
