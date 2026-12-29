# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkstationPreviewSessionLog(BaseModel):
    """Audit payload for a preview session opened while the organization is in audit mode."""

    port: int
    """Port the preview was authorized for."""

    resource_id: str
    """Id of the workstation."""

    ttl_seconds: int
    """Lifetime of the capability minted, in seconds. The preview cookie is
    the capability and the proxy re-runs no live check, so this is how long
    the unrecorded channel stayed open at most."""

    workstation_id: UUID

    workstation_name: str
