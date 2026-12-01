# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_escalated_log import AccessRequestEscalatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestEscalatedVariant(BaseModel):
    """An access request collected its organization endorsements and went to the platform team."""

    data: AccessRequestEscalatedLog

    type: t.Literal["access_request_escalated"] = "access_request_escalated"
