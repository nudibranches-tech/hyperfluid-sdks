# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .console_authz_decision_log import ConsoleAuthzDecisionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventConsoleAuthzDecisionVariant(BaseModel):
    """The `AuditLogEventConsoleAuthzDecisionVariant` object."""

    data: ConsoleAuthzDecisionLog

    type: t.Literal["console_authz_decision"] = "console_authz_decision"
