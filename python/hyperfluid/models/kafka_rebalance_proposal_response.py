# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaRebalanceProposalResponse(BaseModel):
    """What the proposal of a rebalance would move."""

    data_to_move_mb: int

    leader_movements: int

    replica_movements: int
