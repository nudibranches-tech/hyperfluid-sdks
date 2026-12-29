# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_rebalance_proposal_response import KafkaRebalanceProposalResponse


@dataclasses.dataclass(kw_only=True)
class KafkaRebalanceResponse(BaseModel):
    """The rebalance of a cluster."""

    state: str
    """`Requested` (the platform has not picked the request up), `PendingProposal`,
    `ProposalReady` (waits for the approval), `Rebalancing`, `Ready`, `NotReady`, `Stopped`,
    or absent when the cluster was never rebalanced."""

    mode: str | None = None
    """`full`, `add-brokers` or `remove-brokers`; absent until the platform picked the request up."""

    proposal: KafkaRebalanceProposalResponse | None = None

    request_id: str | None = None
    """The request in flight; absent once the rebalance ended, or when it was started by a
    change of the broker count."""

    updated_at: str | None = None
    """RFC 3339 time of the last state change."""
