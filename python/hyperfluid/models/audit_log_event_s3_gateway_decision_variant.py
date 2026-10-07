# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .s3_gateway_decision_log import S3GatewayDecisionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventS3GatewayDecisionVariant(BaseModel):
    """The `AuditLogEventS3GatewayDecisionVariant` object."""

    data: S3GatewayDecisionLog

    type: t.Literal["s3_gateway_decision"] = "s3_gateway_decision"
