# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergConnectorDataContainer(BaseModel):
    """The `IcebergConnectorDataContainer` object."""

    data_dock_id: UUID

    id: UUID

    name: str

    s3_bucket: str
