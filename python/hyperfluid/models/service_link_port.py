# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceLinkPort(BaseModel):
    """A `(port, protocol)` pair a link opens on its target. `protocol` is the L4
    protocol spelled as Kubernetes does — `TCP`, `UDP`, or `SCTP`."""

    port: int

    protocol: str
