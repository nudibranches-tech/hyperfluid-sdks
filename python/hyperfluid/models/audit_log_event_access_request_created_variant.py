# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_created_log import AccessRequestCreatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestCreatedVariant(BaseModel):
    """A member opened an access request (ADR-0077)."""

    data: AccessRequestCreatedLog

    type: t.Literal["access_request_created"] = "access_request_created"
