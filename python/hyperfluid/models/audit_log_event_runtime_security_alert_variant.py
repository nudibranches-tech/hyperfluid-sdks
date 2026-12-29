# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .runtime_security_alert_log import RuntimeSecurityAlertLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRuntimeSecurityAlertVariant(BaseModel):
    """A runtime-security detection fired on a node."""

    data: RuntimeSecurityAlertLog

    type: t.Literal["runtime_security_alert"] = "runtime_security_alert"
