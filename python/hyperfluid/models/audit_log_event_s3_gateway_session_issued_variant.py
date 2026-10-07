# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .s3_gateway_session_issued_log import S3GatewaySessionIssuedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventS3GatewaySessionIssuedVariant(BaseModel):
    """The `AuditLogEventS3GatewaySessionIssuedVariant` object."""

    data: S3GatewaySessionIssuedLog

    type: t.Literal["s3_gateway_session_issued"] = "s3_gateway_session_issued"
