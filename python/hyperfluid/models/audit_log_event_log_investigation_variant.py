# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .log_investigation_log import LogInvestigationLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventLogInvestigationVariant(BaseModel):
    """A log investigation run was started, ended, deleted or purged, or called the model (ADR-0080). Ids and counts only."""

    data: LogInvestigationLog

    type: t.Literal["log_investigation"] = "log_investigation"
