# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .data_access_baseline import DataAccessBaseline, DataAccessBaselineLiteral


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockSecuritySettingsBody(BaseModel):
    """Request to update datadock security settings."""

    column_label_matching: bool | None | Unset = UNSET

    contextual_restrictions_enabled: bool | None | Unset = UNSET

    data_access_baseline: (
        DataAccessBaseline | DataAccessBaselineLiteral | None | Unset
    ) = UNSET

    office_hours_override: str | None | Unset = UNSET
    """Office hours override: "inherit", "enabled", or "disabled" """

    read_only_mode: bool | None | Unset = UNSET

    rls_enabled_catalogs: list[str] | None | Unset = UNSET

    rls_enabled_schemas: list[str] | None | Unset = UNSET

    rls_enabled_tables: list[str] | None | Unset = UNSET

    rls_label_column: str | None | Unset = UNSET

    sensitivity_enforcement: bool | None | Unset = UNSET

    table_label_matching: bool | None | Unset = UNSET


class UpdateDataDockSecuritySettingsBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateDataDockSecuritySettingsBody` as a dict, keyed by its JSON names: methods take either."""

    column_label_matching: bool | None

    contextual_restrictions_enabled: bool | None

    data_access_baseline: DataAccessBaseline | DataAccessBaselineLiteral | None

    office_hours_override: str | None
    """Office hours override: "inherit", "enabled", or "disabled" """

    read_only_mode: bool | None

    rls_enabled_catalogs: list[str] | None

    rls_enabled_schemas: list[str] | None

    rls_enabled_tables: list[str] | None

    rls_label_column: str | None

    sensitivity_enforcement: bool | None

    table_label_matching: bool | None
