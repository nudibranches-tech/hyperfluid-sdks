# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_access_baseline import DataAccessBaseline


@dataclasses.dataclass(kw_only=True)
class EffectiveSecuritySettingsResponse(BaseModel):
    """Response for effective security settings."""

    column_label_matching: bool

    contextual_restrictions_enabled: bool

    data_access_baseline: DataAccessBaseline

    office_hours_enabled: bool

    read_only_mode: bool

    rls_enabled_catalogs: list[str]

    rls_enabled_schemas: list[str]

    rls_enabled_tables: list[str]

    rls_label_column: str

    sensitivity_enforcement: bool

    table_label_matching: bool

    zero_trust_mode: bool

    office_hours_end_utc: str | None = None

    office_hours_start_utc: str | None = None
