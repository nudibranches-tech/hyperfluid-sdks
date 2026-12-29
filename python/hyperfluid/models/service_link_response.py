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
    """A service link as surfaced to the console UI."""

    consumer: ServiceRef

    harbor: HarborRef

    name: str
    """Name of the link, its identifier within an environment. Empty when the caller may not read
    one of the two ends, since it can spell it."""

    ports: list[ServiceLinkPort]
    """The `(port, protocol)` pairs opened for this link; empty until the link is applied."""

    ready: bool
    """Whether the link is ready."""

    target: ServiceRef

    target_port_names: list[str]
    """The virtual machine ports the link was created to open, by name. Set on
    the create response only: the list and the environment map are served
    from the read model, which projects the resolved `ports` below and not
    the request."""
