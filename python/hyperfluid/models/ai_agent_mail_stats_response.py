# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentMailStatsResponse(BaseModel):
    """Mail activity counters as reported by the agent runtime. In-memory on the
    pod: they reset on restart (persistent activity is a later milestone)."""

    enabled: bool
    """Whether the runtime has the mail interface configured."""

    errors: int
    """Messages that could not be handled: an error reply, or a reply given up on
    after its send failed repeatedly. NOT incremented while a reply is still
    being retried — see `undelivered` for that."""

    ignored_senders: int
    """Messages dropped by the sender allowlist."""

    received: int
    """Messages fetched and processed, whatever the outcome."""

    replied: int
    """Answers emailed back."""

    last_reply_at: str | None = None
    """RFC3339 timestamp of the last successful reply."""

    undelivered: int | None = None
    """Replies generated but not yet delivered, waiting on a send that keeps
    failing. A gauge, not a counter: it returns to zero when they go out or are
    given up on (at which point `errors` counts one).

    `serde(default)` so a console talking to an agent from before this field
    existed — mid-rollout — reads zero instead of failing the whole response."""
