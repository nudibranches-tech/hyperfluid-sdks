# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_preview_session_log import WorkstationPreviewSessionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventWorkstationPreviewSessionVariant(BaseModel):
    """A preview session was opened into a workstation while the organization was in audit mode. It
    records that an unrecorded interactive channel was available, and for how long."""

    data: WorkstationPreviewSessionLog

    type: t.Literal["workstation_preview_session"] = "workstation_preview_session"
