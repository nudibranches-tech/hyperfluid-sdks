# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .environment_kind import EnvironmentKind
    from .pin_action import PinAction


@dataclasses.dataclass(kw_only=True)
class PinLedgerRow(BaseModel):
    """One row of the pin ledger (append-only): which release an environment took, from which, who
    put it there and when. A release that was in Production and is not now is Replaced."""

    action: PinAction

    at: datetime

    environment: EnvironmentKind

    id: UUID

    release_id: UUID

    by: UUID | None = None
    """Absent on a row recovered from history that did not name the person."""

    from_number: int | None = None

    from_release_id: UUID | None = None
    """The release the environment ran before; absent on its first pin."""

    reason: str | None = None

    release_number: int | None = None
