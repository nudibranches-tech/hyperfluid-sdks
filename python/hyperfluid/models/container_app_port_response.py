# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .app_protocol import AppProtocol
    from .port_protocol import PortProtocol


@dataclasses.dataclass(kw_only=True)
class ContainerAppPortResponse(BaseModel):
    """One port the container listens on, as returned to the UI."""

    container_port: int

    primary: bool
    """Whether public routes and the default health probe target this port."""

    protocol: PortProtocol

    app_protocol: AppProtocol | None = None

    name: str | None = None
    """`null` for an app still on the deprecated single-`port` form, which
    carries no name to report."""
