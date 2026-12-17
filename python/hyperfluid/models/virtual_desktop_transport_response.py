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

    bluewarp_ready: bool
    """The operator's `DesktopReady` is `True`: a Bluewarp session can reach
    the desktop."""

    restart_required: bool
    """The running desktop started on RDP: nothing reaches it until it is
    restarted, which brings it up on Bluewarp with its disk."""

    effective: DesktopTransport | None = None

    host_state: BluewarpHostState | None = None

    not_ready_reason: str | None = None
    """Its reason while it is not."""
