# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .health_thresholds import HealthThresholds
    from .iceberg_health_summary import IcebergHealthSummary
    from .iceberg_table_health import IcebergTableHealth


@dataclasses.dataclass(kw_only=True)
class IcebergHealthReport(BaseModel):
    """The health list, plus the verdict of the catalog as a whole."""

    summary: IcebergHealthSummary

    tables: list[IcebergTableHealth]
    """Worst first, then stalest — the order someone reading top-down wants."""

    thresholds: HealthThresholds
