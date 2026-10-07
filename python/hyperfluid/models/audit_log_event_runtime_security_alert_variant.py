# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .runtime_security_alert_log import RuntimeSecurityAlertLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRuntimeSecurityAlertVariant(BaseModel):
    """A runtime-security detection fired on a node. Emitted by Falco and
    ingested through the internal runtime-security router.

    Attribution is best-effort: the enclosing request's `organization_id`
    is `None` for platform namespaces and for anything the namespace-label
    resolver could not place. Those are surfaced as "unattributed", never
    silently dropped — see `runtime_security::attribution`."""

    data: RuntimeSecurityAlertLog

    type: t.Literal["runtime_security_alert"] = "runtime_security_alert"
