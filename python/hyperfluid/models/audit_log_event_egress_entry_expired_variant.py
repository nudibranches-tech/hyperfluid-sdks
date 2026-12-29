# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_entry_expired_log import EgressEntryExpiredLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressEntryExpiredVariant(BaseModel):
    """An entry of the organization's egress list expired and was removed."""

    data: EgressEntryExpiredLog

    type: t.Literal["egress_entry_expired"] = "egress_entry_expired"
