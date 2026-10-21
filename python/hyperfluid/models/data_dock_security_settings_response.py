# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_access_baseline import DataAccessBaseline


@dataclasses.dataclass(kw_only=True)
class DataDockSecuritySettingsResponse(BaseModel):
    """Response for datadock security settings."""

    column_label_matching: bool

    contextual_restrictions_enabled: bool

    created_at: datetime

    data_dock_id: UUID

    read_only_mode: bool

    rls_enabled_catalogs: list[str]

    rls_enabled_schemas: list[str]

    rls_enabled_tables: list[str]

    rls_label_column: str

    sensitivity_enforcement: bool

    table_label_matching: bool

    updated_at: datetime

    data_access_baseline: DataAccessBaseline | None = None

    office_hours_enabled: bool | None = None
