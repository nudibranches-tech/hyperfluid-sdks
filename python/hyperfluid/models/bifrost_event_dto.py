# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostEventDto(BaseModel):
    """The `BifrostEventDto` object."""

    ts: str
    """RFC3339 timestamp."""

    bytes_scanned: int | None = None

    data_dock_id: UUID | None = None

    duration_ms: int | None = None

    error_type: str | None = None

    principal_id: str | None = None

    principal_name: str | None = None

    principal_type: str | None = None

    protocol: str | None = None

    query_fingerprint: str | None = None

    query_id: str | None = None

    rows_returned: int | None = None

    status: str | None = None

    table: str | None = None
