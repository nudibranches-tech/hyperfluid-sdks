# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bluewarp_host_state import BluewarpHostState
    from .desktop_transport import DesktopTransport


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopTransportResponse(BaseModel):
    """The transport of a desktop."""

    bluewarp_allowed: bool

    bluewarp_available: bool
    """The install has a usable Bluewarp configuration (whatever the
    organization's rule says): the page offers the transport setting only
    then (on an install without Bluewarp every desktop runs RDP and the
    transport `PUT` answers `DESKTOP_BLUEWARP_UNAVAILABLE`)."""

    bluewarp_ready: bool
    """The operator's `BluewarpReady` condition is `True`."""

    default: DesktopTransport

    rdp_allowed: bool

    configured: DesktopTransport | None = None

    effective: DesktopTransport | None = None

    host_state: BluewarpHostState | None = None

    not_ready_reason: str | None = None
    """Its reason while it is not."""

    pending: DesktopTransport | None = None

    reason: str | None = None
    """Why (`Override`, `Default`, `NotAllowed`, `BluewarpNotConfigured`)."""
