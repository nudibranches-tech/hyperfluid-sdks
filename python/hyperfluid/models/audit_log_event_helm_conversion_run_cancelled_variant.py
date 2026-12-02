# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_run_cancelled_log import HelmConversionRunCancelledLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionRunCancelledVariant(BaseModel):
    """A Helm Conversion run was cancelled by a member."""

    data: HelmConversionRunCancelledLog

    type: t.Literal["helm_conversion_run_cancelled"] = "helm_conversion_run_cancelled"
