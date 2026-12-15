# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .foreign_airflow_connection_response import ForeignAirflowConnectionResponse


@dataclasses.dataclass(kw_only=True)
class ForeignAirflowConnectionsResponse(BaseModel):
    """The `ForeignAirflowConnectionsResponse` object."""

    connections: list[ForeignAirflowConnectionResponse]

    truncated: bool
    """The operator capped the inventory or stopped its listing early."""

    changed_at: str | None = None
    """When the operator last saw the inventory change (RFC 3339); absent
    until it has published one."""
