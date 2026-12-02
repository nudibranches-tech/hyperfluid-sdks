# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_run_started_log import HelmConversionRunStartedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionRunStartedVariant(BaseModel):
    """A Helm Conversion run was started. Names every secret the run will use, so each use of the organization's credentials names who asked."""

    data: HelmConversionRunStartedLog

    type: t.Literal["helm_conversion_run_started"] = "helm_conversion_run_started"
