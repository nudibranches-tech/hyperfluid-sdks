# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_port import ServiceLinkPort
    from .service_ref import ServiceRef


@dataclasses.dataclass(kw_only=True)
class CreateServiceLinkRequestBody(BaseModel):
    """The `CreateServiceLinkRequestBody` object."""

    consumer: ServiceRef

    target: ServiceRef

    target_ports: list[ServiceLinkPort] | None = None
    """Specific target ports to open. Empty ⇒ the operator resolves the default
    (a ContainerApp's primary port, or a fixed-port kind's known port)."""
