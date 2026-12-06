# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_replaced_log import AccessRequestReplacedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestReplacedVariant(BaseModel):
    """The requester replaced an open access request with a new one."""

    data: AccessRequestReplacedLog

    type: t.Literal["access_request_replaced"] = "access_request_replaced"
