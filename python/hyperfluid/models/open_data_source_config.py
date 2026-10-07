# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OpenDataSourceConfig(BaseModel):
    """Open Data connector source configuration"""

    dataset_id: str
    """Dataset identifier from the open data catalog (e.g., "rnic")"""
