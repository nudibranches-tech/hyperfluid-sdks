# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DashboardVariable(BaseModel):
    """A dashboard-level filter (issue #2948). Its value is substituted into
    widget SQL wherever `{{name}}` appears; substitution happens client-side
    with typed escaping, and Bifrost's SELECT-only validator is the security
    backstop (a value that tries to inject non-SELECT is rejected at execution)."""

    name: str
    """Placeholder name; `{{name}}` in widget SQL is replaced by the value."""

    var_type: str
    """"text" | "number" | "date" | "date_range" | "select"."""

    default: str | None | Unset = UNSET
    """Default value (string form; date_range is "start,end")."""

    label: str | None | Unset = UNSET
    """Human label for the filter bar."""

    options_sql: str | None | Unset = UNSET
    """For `select`: a SELECT returning one column of options."""
