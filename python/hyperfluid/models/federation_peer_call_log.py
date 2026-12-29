# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audit_phase import AuditPhase
    from .peer_call_report import PeerCallReport


@dataclasses.dataclass(kw_only=True)
class FederationPeerCallLog(BaseModel):
    """One record of a call with a federation peer."""

    call: PeerCallReport

    call_id: UUID

    phase: AuditPhase

    record_id: UUID
    """Derived from the call and the phase: writing the same moment of the same
    call twice leaves one record."""

    repeated: int
    """How many refusals the record stands for; 1 otherwise."""

    resource_id: str
    """The peer's federation id, `unknown` when no signature vouched for it."""
