# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .s3_gateway_gate_denied_log import S3GatewayGateDeniedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventS3GatewayGateDeniedVariant(BaseModel):
    """A request the S3 gateway refused before any policy ran (unsigned,
    unknown credential…). Unattributable to a principal by nature; kept
    because it is the only record of a credential-forgery attempt."""

    data: S3GatewayGateDeniedLog

    type: t.Literal["s3_gateway_gate_denied"] = "s3_gateway_gate_denied"
