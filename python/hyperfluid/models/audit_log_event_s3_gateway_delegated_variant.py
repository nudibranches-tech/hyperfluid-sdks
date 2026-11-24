# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .s3_gateway_delegated_log import S3GatewayDelegatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventS3GatewayDelegatedVariant(BaseModel):
    """A bucket operation the S3 gateway delegated to the platform's control backend."""

    data: S3GatewayDelegatedLog

    type: t.Literal["s3_gateway_delegated"] = "s3_gateway_delegated"
