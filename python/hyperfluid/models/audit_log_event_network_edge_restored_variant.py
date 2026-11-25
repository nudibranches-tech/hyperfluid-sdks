# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_edge_audit_log import NetworkEdgeAuditLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventNetworkEdgeRestoredVariant(BaseModel):
    """A principal restored a cut edge of the network map."""

    data: NetworkEdgeAuditLog

    type: t.Literal["network_edge_restored"] = "network_edge_restored"
