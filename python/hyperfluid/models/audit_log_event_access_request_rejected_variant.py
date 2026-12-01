# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_rejected_log import AccessRequestRejectedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestRejectedVariant(BaseModel):
    """An access request was rejected."""

    data: AccessRequestRejectedLog

    type: t.Literal["access_request_rejected"] = "access_request_rejected"
