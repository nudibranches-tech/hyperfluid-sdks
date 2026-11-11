# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .s3_gateway_access_summary_log import S3GatewayAccessSummaryLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventS3GatewayAccessSummaryVariant(BaseModel):
    """Allowed reads or lists of a platform service account the S3 gateway
    folded into one record per operation, session, bucket and window."""

    data: S3GatewayAccessSummaryLog

    type: t.Literal["s3_gateway_access_summary"] = "s3_gateway_access_summary"
