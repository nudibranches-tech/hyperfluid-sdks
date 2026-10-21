# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .console_session_phase import ConsoleSessionPhase


@dataclasses.dataclass(kw_only=True)
class VirtualMachineConsoleSessionLog(BaseModel):
    """Audit payload for a browser console session on a virtual machine. The
    actor is the enclosing request's `oauth_id`.

    The console carries keyboard-and-screen control of the guest, so the ledger
    records who attached to which VM and for how long; the bytes relayed are
    never captured."""

    console_kind: str
    """`graphical` or `serial`."""

    phase: ConsoleSessionPhase

    resource_id: str
    """`<harbor_slug>/<virtual_machine_id>`, the VM's HRN path, named
    `resource_id` so the audit-log API's existing
    `event->'data'->>'resource_id'` filter reaches this event."""

    virtual_machine_id: UUID

    duration_seconds: int | None = None
    """Seconds the session stayed open. Absent on `opened`."""

    end_reason: str | None = None
    """Why a `closed` session ended: `browser`, `guest`, `token_expired`,
    `access_revoked` or `error`. Absent on `opened`."""
