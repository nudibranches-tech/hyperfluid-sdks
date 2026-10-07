# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .platform_admin_action_log import PlatformAdminActionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventPlatformAdminActionVariant(BaseModel):
    """A platform administrator changed org-level commercial state from the
    cockpit (plan, quota overrides, feature toggles). The actor is the
    VALIDATED platform-realm JWT subject, recorded at the mutation site."""

    data: PlatformAdminActionLog

    type: t.Literal["platform_admin_action"] = "platform_admin_action"
