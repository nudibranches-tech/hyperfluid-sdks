# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionDeliveryFailedLog(BaseModel):
    """The `HelmConversionDeliveryFailedLog` object."""

    code: str
    """The closed delivery error code."""

    harbor_id: UUID

    run_id: UUID
