# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .desktop_transport import DesktopTransport
    from .virtual_desktop_channel_limits import VirtualDesktopChannelLimits
    from .virtual_desktop_end_reason import VirtualDesktopEndReason
    from .virtual_desktop_session_phase import VirtualDesktopSessionPhase


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopSessionLog(BaseModel):
    """Audit payload for one step of a virtual desktop session. The
    actor is the enclosing request's `oauth_id`, or the console job's identity
    for the steps it observes."""

    clipboard: bool
    """The clipboard channel was allowed for this session."""

    file_transfer: bool
    """The file-transfer channel was allowed for this session."""

    guest_username: str
    """The guest account the session logs in as."""

    phase: VirtualDesktopSessionPhase

    recording: bool
    """The session is recorded. Always `false` in v1: no recorder exists."""

    resource_id: str
    """`<harbor slug>/<virtual machine id>`, the VM's HRN path, named
    `resource_id` so the audit-log API's existing
    `event->'data'->>'resource_id'` filter reaches this event."""

    virtual_machine_id: UUID

    break_glass_reason: str | None = None
    """The reason the caller gave. `break_glass` only."""

    channel_limits: VirtualDesktopChannelLimits | None = None

    client: str | None = None
    """The client kind of a Bluewarp session (`web`). Absent on RDP."""

    duration_seconds: int | None = None
    """Seconds the session ran. `ended` only."""

    end_reason: VirtualDesktopEndReason | None = None

    grants: list[str] | None = None
    """The session's grants: `view`, `control` and the channel grants (`clipboard_to_host`,
    `file_from_host`, `audio_out`, `drive_to_host`…). Absent on older entries and on RDP."""

    host_reason: str | None = None
    """The host's own end reason, from its events (`client_closed`,
    `lease_expired`, `hard_end`, `terminated`, `taken_over`,
    `host_shutdown`). Bluewarp `ended` only."""

    revoke_check: str | None = None
    """The refusal code that revoked the session (a mint refusal code, or
    `DESTINATION_MISMATCH`, `UNTRACKED`, `OWNER_NOT_MEMBER`,
    `GATEWAY_UNAVAILABLE`, `TRANSPORT_FORBIDDEN`, `IDENTITY_MISMATCH`).
    `ended` with `revoked` only."""

    session_id: UUID | None = None
    """The session id (the token's `jti`). Absent for `break_glass`, which is
    not a desktop session."""

    transport: DesktopTransport | None = None
