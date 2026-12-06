# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_relinquished_log import AccessRelinquishedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRelinquishedVariant(BaseModel):
    """The requester gave back the access a request wrote."""

    data: AccessRelinquishedLog

    type: t.Literal["access_relinquished"] = "access_relinquished"
