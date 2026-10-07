# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SqlCopilotResponse(BaseModel):
    """The `SqlCopilotResponse` object."""

    model: str
    """Model that produced the SQL."""

    sql: str
    """No SELECT-only restriction — unlike the dashboards copilot, Tiny
    Query is a general SQL IDE (the scheduled-queries feature is built
    around INSERT/CTAS rollups), and running the result is still a
    separate, explicit action."""

    statement_type: str
    """Leading-keyword classification of `sql` (SELECT/INSERT/CTAS/DDL/
    DELETE/UPDATE/OTHER, see `detect_statement_type`) — lets the frontend
    hold the review popover open and flag non-SELECT output instead of
    silently dropping it into the editor."""

    notes: str | None = None
    """Copilot commentary shown alongside the result (assumptions, caveats)."""
