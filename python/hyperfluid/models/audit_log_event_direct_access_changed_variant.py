# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .direct_access_changed_log import DirectAccessChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventDirectAccessChangedVariant(BaseModel):
    """Access was changed outside an access request: one record per direct change."""

    data: DirectAccessChangedLog

    type: t.Literal["direct_access_changed"] = "direct_access_changed"
