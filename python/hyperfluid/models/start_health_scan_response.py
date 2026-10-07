# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .iceberg_health_scan import IcebergHealthScan


@dataclasses.dataclass(kw_only=True)
class StartHealthScanResponse(BaseModel):
    """Result of asking for a sweep."""

    scan: IcebergHealthScan
