# this file is @generated
import typing as t

from ..serialization import StrEnum


class CreditLedgerSort(StrEnum):
    """Sortable columns of the credit statement (`sort` on `GET .../credits/ledger`).
    A closed vocabulary: the repository maps each variant to a fixed `ORDER BY`
    fragment, so caller input never reaches the SQL.

    Only the two orders a statement reads sensibly in. Each line carries the
    balance it left behind (`balance_after_micro_credits`, stored when the line
    was written), so the value stays right in any order, but a running balance
    only reads as one in time order."""

    CREATED_AT = "created_at"
    AMOUNT = "amount"


CreditLedgerSortLiteral: t.TypeAlias = t.Literal["created_at", "amount"]
"""The values of :class:`CreditLedgerSort`, which arguments take as plain strings too."""
