# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_delivery_failed_log import HelmConversionDeliveryFailedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionDeliveryFailedVariant(BaseModel):
    """A delivery failed; the closed code only."""

    data: HelmConversionDeliveryFailedLog

    type: t.Literal["helm_conversion_delivery_failed"] = (
        "helm_conversion_delivery_failed"
    )
