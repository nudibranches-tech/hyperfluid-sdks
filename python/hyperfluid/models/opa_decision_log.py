# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OpaDecisionLog(BaseModel):
    """The `OPADecisionLog` object."""

    decision_id: str

    labels: dict[str, t.Any]

    path: str

    requested_by: str

    timestamp: str

    bundles: dict[str, t.Any] | None = None

    delegated: dict[str, t.Any] | None = None

    erased: list[str] | None = None

    gate: dict[str, t.Any] | None = None

    gateway: dict[str, t.Any] | None = None

    input: dict[str, t.Any] | None = None

    masked: list[str] | None = None

    metrics: dict[str, t.Any] | None = None

    nd_builtin_cache: bool | None = None

    query: str | None = None

    req_id: int | None = None

    request_context: dict[str, t.Any] | None = None

    result: dict[str, t.Any] | None = None

    session_event: dict[str, t.Any] | None = None

    span_id: str | None = None

    trace_id: str | None = None
