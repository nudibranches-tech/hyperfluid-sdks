# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualMachineDesktopResponse(BaseModel):
    """The desktop block of a virtual machine response."""

    clipboard: bool
    """The desktop was created asking for the clipboard. It does not say what a
    session gets: the organization's channel rule decides, and
    `clipboard_opted_out` turns it off on this desktop."""

    file_transfer: bool
    """The same for file transfer; see `file_transfer_opted_out`."""

    guest_username: str
    """The guest account the owner logs into."""

    owner_is_member: bool
    """Whether the owner is still a member of the organization. A desktop whose
    owner left is stopped and its password rotated; nobody inherits it."""

    owner_user_id: UUID
    """The owner's OIDC `sub`: the only identity a session can be opened for."""

    ready: bool
    """Whether a session can be opened: the readiness condition of the
    transport the desktop runs on is `True` (`BluewarpReady` on a desktop
    whose effective transport is Bluewarp, `DesktopReady` otherwise)."""

    clipboard_opted_out: bool | None = None
    """The clipboard is off on this desktop for good, whatever its
    organization allows. `false`: the desktop follows its
    organization's channel rule."""

    file_transfer_opted_out: bool | None = None
    """File transfer and the shared folder are off on this desktop for good,
    whatever its organization allows. `false`: the desktop
    follows its organization's channel rule."""

    not_ready_reason: str | None = None
    """That condition's reason while it is not `True`; absent when ready or
    when the platform has not reported the condition yet."""
