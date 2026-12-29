# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkArtifactResponse(BaseModel):
    """The `FlinkArtifactResponse` object."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    sha256: str

    size_bytes: int

    version: str

    uploaded_by: UUID | None = None
