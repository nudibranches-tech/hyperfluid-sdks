# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_retried_log import AccessRequestRetriedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestRetriedVariant(BaseModel):
    """An approver put an access request that failed to apply back in the apply queue."""

    data: AccessRequestRetriedLog

    type: t.Literal["access_request_retried"] = "access_request_retried"
