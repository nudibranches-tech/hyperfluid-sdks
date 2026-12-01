# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_cancelled_log import AccessRequestCancelledLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestCancelledVariant(BaseModel):
    """The requester withdrew an open access request."""

    data: AccessRequestCancelledLog

    type: t.Literal["access_request_cancelled"] = "access_request_cancelled"
