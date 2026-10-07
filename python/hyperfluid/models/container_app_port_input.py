# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .app_protocol import AppProtocol
    from .port_protocol import PortProtocol


@dataclasses.dataclass(kw_only=True)
class ContainerAppPortInput(BaseModel):
    """One port the container listens on."""

    container_port: int
    """Port the container listens on."""

    name: str
    """Name of the port, unique within the app, e.g. `http` or `metrics`.
    DNS-1123 label, at most 15 characters (a Kubernetes `ServicePort.name`)."""

    app_protocol: AppProtocol | None | Unset = UNSET

    primary: bool | None = None
    """Marks the port that public routes and the default health probe target.
    Optional when the app declares a single port with an `app_protocol`."""

    protocol: PortProtocol | None = None
