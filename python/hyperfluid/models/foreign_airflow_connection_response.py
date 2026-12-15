# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .foreign_connection_reachability import ForeignConnectionReachability


@dataclasses.dataclass(kw_only=True)
class ForeignAirflowConnectionResponse(BaseModel):
    """One foreign row: exactly what the operator publishes (D8), plus the verdict."""

    conn_id: str

    conn_type: str

    reachability: ForeignConnectionReachability

    host: str | None = None

    port: int | None = None
