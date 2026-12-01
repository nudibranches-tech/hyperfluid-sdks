# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_approved_log import AccessRequestApprovedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestApprovedVariant(BaseModel):
    """An eligible approver approved an access request; `approvals` of `required_approvals` are in."""

    data: AccessRequestApprovedLog

    type: t.Literal["access_request_approved"] = "access_request_approved"
