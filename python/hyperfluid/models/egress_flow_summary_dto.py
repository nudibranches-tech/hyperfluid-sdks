# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_destination_kind_dto import EgressDestinationKindDto
    from .egress_verdict_dto import EgressVerdictDto


@dataclasses.dataclass(kw_only=True)
class EgressFlowSummaryDto(BaseModel):
    """One aggregated (destination, verdict, port) row."""

    count: int

    destination: str

    kind: EgressDestinationKindDto

    last_seen: datetime

    verdict: EgressVerdictDto

    port: int | None = None
    """Destination port shared by every flow counted in this row — the same
    host on two ports is two rows. `null` when the L4 protocol was neither
    TCP nor UDP."""
