# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_channel_rules_log import VirtualDesktopChannelRulesLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVirtualDesktopChannelRulesVariant(BaseModel):
    """An organization administrator replaced the organization's rule on the
    session channels of its virtual desktops: which
    rights and limits, before and after."""

    data: VirtualDesktopChannelRulesLog

    type: t.Literal["virtual_desktop_channel_rules"] = "virtual_desktop_channel_rules"
