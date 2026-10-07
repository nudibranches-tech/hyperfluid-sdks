# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dev_workstation_network_response import DevWorkstationNetworkResponse


@dataclasses.dataclass(kw_only=True)
class DevWorkstationEgressResponse(BaseModel):
    """Response for `GET /api/dev/workstations/{id}/egress` and the network PATCH."""

    effective_fqdns: list[str]
    """The FQDN allow-list the operator actually rendered into the
    `CiliumNetworkPolicy` on its most recent successful apply."""

    network: DevWorkstationNetworkResponse

    pending: bool
    """`true` when the CR's `spec` has moved ahead of what the operator last
    observed (`status.egressObservedGeneration != metadata.generation`) —
    i.e. `effective_fqdns` may not reflect `network` yet."""
