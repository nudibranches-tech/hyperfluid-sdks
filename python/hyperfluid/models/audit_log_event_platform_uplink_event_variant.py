# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .platform_uplink_event_log import PlatformUplinkEventLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventPlatformUplinkEventVariant(BaseModel):
    """A platform-level record of the platform uplink (ADR-0071): an admin
    changed an uplink, or the uplink acted. Carries no organization."""

    data: PlatformUplinkEventLog

    type: t.Literal["platform_uplink_event"] = "platform_uplink_event"
