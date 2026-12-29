# this file is @generated
import typing as t

from ..serialization import StrEnum


class CreditLedgerSort(StrEnum):
    """Sortable columns of the credit statement (`sort` on `GET .../credits/ledger`).
    A closed vocabulary: the repository maps each variant to a fixed `ORDER BY`
    fragment, so caller input never reaches the SQL."""

    CREATED_AT = "created_at"
    AMOUNT = "amount"


CreditLedgerSortLiteral: t.TypeAlias = t.Literal["created_at", "amount"]
"""The values of :class:`CreditLedgerSort`, which arguments take as plain strings too."""
