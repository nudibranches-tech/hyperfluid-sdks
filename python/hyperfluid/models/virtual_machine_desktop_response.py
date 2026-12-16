# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualMachineDesktopResponse(BaseModel):
    """The desktop block of a virtual machine response (ADR-0078)."""

    clipboard: bool

    file_transfer: bool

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

    not_ready_reason: str | None = None
    """That condition's reason while it is not `True`; absent when ready or
    when the operator has not reported the condition yet."""
