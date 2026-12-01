# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_applied_log import AccessRequestAppliedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestAppliedVariant(BaseModel):
    """An approved access request was applied (a grant written, or already held)."""

    data: AccessRequestAppliedLog

    type: t.Literal["access_request_applied"] = "access_request_applied"
