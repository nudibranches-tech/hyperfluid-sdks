# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_transport_response import VirtualDesktopTransportResponse


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopResponse(BaseModel):
    """One of the caller's desktops."""

    clipboard: bool

    file_transfer: bool

    guest_username: str

    harbor_id: UUID

    name: str

    open_sessions: int
    """Sessions open now."""

    ready: bool
    """Whether a session can be opened now, on the transport the desktop
    runs: `DesktopReady` on RDP; on Bluewarp, `BluewarpReady` and a host
    that answers with its encoder and the owner's session running."""

    transport: VirtualDesktopTransportResponse

    virtual_machine_id: UUID

    not_ready_reason: str | None = None
    """Why not: the reason of that condition, or on Bluewarp `HostStarting`,
    `CodecLoading`, `CodecUnavailable`, `SessionStarting`, `SessionFailed`."""

    phase: str | None = None
    """The VM's phase, as the operator last reported it."""
