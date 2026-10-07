# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WidgetHealth(BaseModel):
    """Per-widget result of a dashboard health check (issue #2961)."""

    ok: bool

    title: str

    widget_id: UUID

    error: str | None = None
    """The Trino validation error when `ok` is false."""
