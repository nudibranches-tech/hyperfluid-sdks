# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_narrowed_log import AccessRequestNarrowedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestNarrowedVariant(BaseModel):
    """An access request was rejected."""

    data: AccessRequestNarrowedLog

    type: t.Literal["access_request_narrowed"] = "access_request_narrowed"
