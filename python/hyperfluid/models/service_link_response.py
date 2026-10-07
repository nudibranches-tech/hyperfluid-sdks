# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .harbor_ref import HarborRef
    from .service_link_port import ServiceLinkPort
    from .service_ref import ServiceRef


@dataclasses.dataclass(kw_only=True)
class ServiceLinkResponse(BaseModel):
    """A service link as surfaced to the console UI. Built directly from the CRD —
    there is no database row (links are pure custom resources)."""

    consumer: ServiceRef

    harbor: HarborRef

    name: str
    """The CRD object name (also the link's identifier within a harbor)."""

    ports: list[ServiceLinkPort]
    """The `(port, protocol)` pairs the operator opened for this link; empty
    until it has reconciled."""

    ready: bool
    """Aggregate readiness from the CRD status conditions."""

    target: ServiceRef
