# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_platform_approved_log import AccessRequestPlatformApprovedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestPlatformApprovedVariant(BaseModel):
    """A platform admin approved an escalated access request."""

    data: AccessRequestPlatformApprovedLog

    type: t.Literal["access_request_platform_approved"] = (
        "access_request_platform_approved"
    )
