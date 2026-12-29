# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_usage_model_kind import AiUsageModelKind
    from .ai_usage_principal_type import AiUsagePrincipalType


@dataclasses.dataclass(kw_only=True)
class AiUsageBreakdownRow(BaseModel):
    """The `AiUsageBreakdownRow` object."""

    decisions: int

    input_tokens: int

    key: str

    label: str

    output_tokens: int

    request_count: int

    cached_input_tokens: int | None = None
    """Prompt tokens served from cache. `null` when nothing
    reported in the window, and on the hourly source."""

    client_error_count: int | None = None
    """4xx answers, guardrail blocks included. `null` on the hourly source."""

    error_count: int | None = None
    """`null` on the hourly source."""

    kind: AiUsageModelKind | None = None

    latency_p95_ms: float | None = None
    """`null` on the hourly source."""

    organization_id: UUID | None = None

    organization_name: str | None = None

    principal_id: str | None = None

    principal_type: AiUsagePrincipalType | None = None

    server_error_count: int | None = None
    """5xx answers and upstream failures. `null` on the hourly source."""

    sublabel: str | None = None
    """Organization slug, or the key prefix of an API key."""
