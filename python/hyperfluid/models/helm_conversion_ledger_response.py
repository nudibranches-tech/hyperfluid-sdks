# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_ledger_entry import HelmConversionLedgerEntry
    from .helm_conversion_ledger_secret import HelmConversionLedgerSecret
    from .helm_conversion_masked_value import HelmConversionMaskedValue


@dataclasses.dataclass(kw_only=True)
class HelmConversionLedgerResponse(BaseModel):
    """The accepted ledger. Model-written text: render it as plain text."""

    entries: list[HelmConversionLedgerEntry]

    masked_values: list[HelmConversionMaskedValue]

    secrets: list[HelmConversionLedgerSecret]
