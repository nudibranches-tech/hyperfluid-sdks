# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .credit_ledger_line import CreditLedgerLine


@dataclasses.dataclass(kw_only=True)
class CreditLedgerResponse(BaseModel):
    """The `CreditLedgerResponse` object."""

    lines: list[CreditLedgerLine]

    total: int
