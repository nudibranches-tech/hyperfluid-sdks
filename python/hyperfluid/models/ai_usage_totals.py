# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiUsageTotals(BaseModel):
    """Totals of one window."""

    active_organizations: int
    """Organizations with at least one request in the window."""

    decisions: int
    """Decisions answered on the public decision route."""

    input_tokens: int

    output_tokens: int

    request_count: int

    total_tokens: int

    cached_input_tokens: int | None = None
    """Prompt tokens the engines served from their prefix cache,
    from `llm_gateway_cached_prompt_tokens`. `null` when the window has no
    such series (no engine reported), never `0`; `null` on the hourly
    source. Billing does not read it."""

    client_error_count: int | None = None
    """The part of `error_count` the caller caused: a 4xx, a guardrail block
    included. `null` on the hourly source."""

    error_count: int | None = None
    """Requests that did not succeed: any `status` other than 2xx and
    `client_disconnect`. `null` on the hourly source, which keeps no status."""

    latency_p50_ms: float | None = None
    """`null` on the hourly source."""

    latency_p95_ms: float | None = None
    """`null` on the hourly source."""

    server_error_count: int | None = None
    """The part of `error_count` the platform or the model caused: a 5xx, an
    upstream timeout or failure. `null` on the hourly source."""

    ttft_p95_ms: float | None = None
    """Time to first token. `null` on the hourly source."""
