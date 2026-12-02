# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionDeliveryAttemptedLog(BaseModel):
    """Where a delivery goes: the same facts on the three delivery events."""

    base_branch: str

    branch: str

    harbor_id: UUID

    remote_url: str

    requester: UUID

    run_id: UUID

    write_secret_id: UUID
