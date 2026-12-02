# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_delivery_attempted_log import (
        HelmConversionDeliveryAttemptedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionDeliveryAttemptedVariant(BaseModel):
    """The delivery gate said yes and the write secret may now be handed to the deliver Job (strict: no record, no secret)."""

    data: HelmConversionDeliveryAttemptedLog

    type: t.Literal["helm_conversion_delivery_attempted"] = (
        "helm_conversion_delivery_attempted"
    )
