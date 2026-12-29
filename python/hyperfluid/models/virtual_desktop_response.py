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
    """The desktop was created asking for the clipboard. It does not say what a
    session gets: see `clipboard_opted_out`."""

    file_transfer: bool
    """The same for file transfer; see `file_transfer_opted_out`."""

    guest_username: str

    harbor_id: UUID

    name: str

    open_sessions: int
    """Sessions open now."""

    ready: bool
    """Whether a Bluewarp session can be opened now: the
    platform's readiness verdict, and a host that answers with its
    encoder and the owner's session running."""

    transport: VirtualDesktopTransportResponse

    virtual_machine_id: UUID

    clipboard_opted_out: bool | None = None
    """The clipboard is off on this desktop for good, whatever its
    organization allows. `false`: the desktop follows its
    organization's channel rule."""

    file_transfer_opted_out: bool | None = None
    """File transfer and the shared folder are off on this desktop for good,
    whatever its organization allows."""

    not_ready_reason: str | None = None
    """Why not: the reason of that condition, or on Bluewarp `HostStarting`,
    `CodecLoading`, `CodecUnavailable`, `SessionStarting`, `SessionFailed`."""

    phase: str | None = None
    """The VM's phase, as the platform last reported it."""
