# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateIcebergDataContainerRequestBody(BaseModel):
    """The `CreateIcebergDataContainerRequestBody` object."""

    data_dock_id: UUID

    name: str

    s3_bucket: str
