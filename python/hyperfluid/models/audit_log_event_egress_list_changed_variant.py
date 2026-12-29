# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_list_changed_log import EgressListChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressListChangedVariant(BaseModel):
    """An egress list of an environment was created, edited or deleted."""

    data: EgressListChangedLog

    type: t.Literal["egress_list_changed"] = "egress_list_changed"
