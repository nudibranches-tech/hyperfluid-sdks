# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .security_decision_log import SecurityDecisionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSecurityDecisionVariant(BaseModel):
    """The `AuditLogEventSecurityDecisionVariant` object."""

    data: SecurityDecisionLog

    type: t.Literal["security_decision"] = "security_decision"
