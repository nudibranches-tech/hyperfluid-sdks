# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_expired_log import AccessRequestExpiredLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestExpiredVariant(BaseModel):
    """An open access request passed its deadline without a decision."""

    data: AccessRequestExpiredLog

    type: t.Literal["access_request_expired"] = "access_request_expired"
