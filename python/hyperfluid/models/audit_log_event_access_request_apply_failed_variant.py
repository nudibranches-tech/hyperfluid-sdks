# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_apply_failed_log import AccessRequestApplyFailedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestApplyFailedVariant(BaseModel):
    """Applying an approved access request failed."""

    data: AccessRequestApplyFailedLog

    type: t.Literal["access_request_apply_failed"] = "access_request_apply_failed"
