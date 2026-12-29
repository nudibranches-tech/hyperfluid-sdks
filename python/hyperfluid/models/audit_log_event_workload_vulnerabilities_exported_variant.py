# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_vulnerabilities_exported_log import (
        WorkloadVulnerabilitiesExportedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventWorkloadVulnerabilitiesExportedVariant(BaseModel):
    """A member exported the vulnerabilities of the organization's workloads. The scope, the
    format and counts: never a vulnerability. The actor is the request's `oauth_id`."""

    data: WorkloadVulnerabilitiesExportedLog

    type: t.Literal["workload_vulnerabilities_exported"] = (
        "workload_vulnerabilities_exported"
    )
