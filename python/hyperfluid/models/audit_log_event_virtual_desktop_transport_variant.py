# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_transport_log import VirtualDesktopTransportLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVirtualDesktopTransportVariant(BaseModel):
    """The per-desktop transport override changed (ADR-0094): set, changed
    or removed by the owner, or by a break-glass holder with a reason."""

    data: VirtualDesktopTransportLog

    type: t.Literal["virtual_desktop_transport"] = "virtual_desktop_transport"
