# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExternalEgressPathResponse(BaseModel):
    """One custom egress host's path, as the operator rendered it: open or
    closed, and why (`EgressOpen`, `DisabledBySecurityRule`,
    `SecurityRuleUnknown`, `ClusterAddress`, `NodeAddress`,
    `ClusterAddressesUnknown`, `TaskNamespacePending`, `HostRefused`,
    `PortsRefused`, `DuplicateHost`)."""

    host: str

    open: bool

    ports: list[int]

    reason: str
