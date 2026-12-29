# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_entry_expiring_log import EgressEntryExpiringLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressEntryExpiringVariant(BaseModel):
    """An entry of the organization's egress list expires soon."""

    data: EgressEntryExpiringLog

    type: t.Literal["egress_entry_expiring"] = "egress_entry_expiring"
