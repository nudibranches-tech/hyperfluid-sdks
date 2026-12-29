# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_environment_list_changed_log import EgressEnvironmentListChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressEnvironmentListChangedVariant(BaseModel):
    """An environment's egress list changed."""

    data: EgressEnvironmentListChangedLog

    type: t.Literal["egress_environment_list_changed"] = (
        "egress_environment_list_changed"
    )
