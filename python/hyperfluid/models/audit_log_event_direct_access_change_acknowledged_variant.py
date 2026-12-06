# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .direct_access_change_acknowledged_log import DirectAccessChangeAcknowledgedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventDirectAccessChangeAcknowledgedVariant(BaseModel):
    """A member acknowledged a direct change of access."""

    data: DirectAccessChangeAcknowledgedLog

    type: t.Literal["direct_access_change_acknowledged"] = (
        "direct_access_change_acknowledged"
    )
