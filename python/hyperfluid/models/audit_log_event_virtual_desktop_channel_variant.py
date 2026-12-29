# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_channel_log import VirtualDesktopChannelLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVirtualDesktopChannelVariant(BaseModel):
    """A channel fact a desktop's Bluewarp host recorded for a session: a clipboard or file transfer, sound started or
    stopped, a shared folder attached, detached or used, a violation.
    Sizes, hashes, names; never content."""

    data: VirtualDesktopChannelLog

    type: t.Literal["virtual_desktop_channel"] = "virtual_desktop_channel"
