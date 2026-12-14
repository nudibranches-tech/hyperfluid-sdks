# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_note import DataNote
    from .pin_ledger_row import PinLedgerRow


@dataclasses.dataclass(kw_only=True)
class DeploymentEvent(BaseModel):
    """One move of the deployment history: a pin of the ledger, with what it did to the data."""

    pin: PinLedgerRow

    data: list[DataNote] | None = None
    """What moving from the release the environment ran to this one did to the data (from the Spec
    of each); empty on a first pin; absent when a Spec could not be read."""
