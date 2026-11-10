# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SqlCopilotRepairContext(BaseModel):
    """Carries a previously-generated SQL statement back to the model along with
    why it didn't validate, so the copilot can fix it instead of starting
    over. Constructed by the handler (not the frontend) when a first
    generation fails `TinyQueryService::validate_sql` — there is no
    user-facing "fix it" trigger yet, unlike the dashboards copilot's repair
    mode, but the shape mirrors it so one is a small addition later."""

    error: str

    sql: str


class SqlCopilotRepairContextParam(t.TypedDict):
    """The JSON of :class:`SqlCopilotRepairContext` as a dict, keyed by its JSON names: methods take either."""

    error: str

    sql: str
