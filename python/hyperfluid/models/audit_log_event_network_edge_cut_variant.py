# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_edge_audit_log import NetworkEdgeAuditLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventNetworkEdgeCutVariant(BaseModel):
    """A principal cut an edge of the network map (#5723): the declaration that
    allowed the path now revokes it."""

    data: NetworkEdgeAuditLog

    type: t.Literal["network_edge_cut"] = "network_edge_cut"
