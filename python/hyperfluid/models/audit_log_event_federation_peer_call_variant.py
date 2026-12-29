# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .federation_peer_call_log import FederationPeerCallLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventFederationPeerCallVariant(BaseModel):
    """A call to or from another installation: its intent, its outcome or its refusal."""

    data: FederationPeerCallLog

    type: t.Literal["federation_peer_call"] = "federation_peer_call"
