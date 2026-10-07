# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DestinationConfig(BaseModel):
    """Configuration for a FileRouter destination
    Allows routing to different Data Docks with specific prefixes"""

    bucket_id: UUID
    """UUID of the bucket Data Container within the destination data dock"""

    data_dock_id: UUID
    """UUID of the destination Data Dock (S3)"""

    prefix: str
    """Prefix path within the destination bucket (e.g., "invoices/processed/")"""
