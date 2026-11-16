# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_file_access_log import WorkstationFileAccessLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventWorkstationFileAccessVariant(BaseModel):
    """An IDE file operation on a dev workstation (read, write, upload,
    download, move, delete, search), recorded as metadata only because the
    organization is in workstation audit mode (ADR-0058 D0.4, D10.6). Same
    audience and same exclusion as [`Self::WorkstationAgentRequest`]: owner
    transcript only, never a tenant `audit_log:read` listing."""

    data: WorkstationFileAccessLog

    type: t.Literal["workstation_file_access"] = "workstation_file_access"
