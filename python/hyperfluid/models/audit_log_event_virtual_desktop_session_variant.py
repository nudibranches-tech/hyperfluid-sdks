# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_session_log import VirtualDesktopSessionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVirtualDesktopSessionVariant(BaseModel):
    """A step of a virtual desktop session (ADR-0078): its authorization,
    its start and end on the gateway, or a break-glass use of the VNC
    console of someone else's desktop. Never carries a credential or a
    token."""

    data: VirtualDesktopSessionLog

    type: t.Literal["virtual_desktop_session"] = "virtual_desktop_session"
