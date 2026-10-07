# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .widget_chart import WidgetChart
    from .widget_layout import WidgetLayout


@dataclasses.dataclass(kw_only=True)
class DashboardWidget(BaseModel):
    """A widget takes its data from exactly one source (text widgets, which carry
    markdown only, from none):
    - SQL: `data_dock_id` + `sql`, run through Bifrost as the viewer;
    - app metrics: `container_app_id` + `promql`, run against the app's own
      custom metrics through the tenant-scoped monitoring API (ADR-0051).

    The source is a set of optional fields rather than a tagged enum so every
    widget already stored in `dashboards.widgets` (top-level `data_dock_id` and
    `sql`) deserialises untouched, with no migration and no `#[serde(untagged)]`
    fallback. [`DashboardWidget::source`] gives the typed view; `spec.rs`
    enforces "exactly one source" on save."""

    chart: WidgetChart

    id: UUID

    layout: WidgetLayout

    title: str

    container_app_id: UUID | None | Unset = UNSET
    """Metrics source: the Container App whose custom metrics the widget
    charts. Must belong to the dashboard's organization and Harbor."""

    data_dock_id: UUID | None | Unset = UNSET
    """SQL source: the Data Dock the widget's SQL runs against (via Bifrost,
    as the viewer). Absent on metrics and text widgets."""

    promql: str | None | Unset = UNSET
    """Metrics source: a PromQL expression (at most 2000 characters), confined
    server-side to the app's own series."""

    sql: str | None = None
    """SQL source: a single SELECT statement (Trino SQL). Validated at save AND
    at execution — the widget of a shared dashboard must never run writes.
    Empty on metrics and text widgets."""
