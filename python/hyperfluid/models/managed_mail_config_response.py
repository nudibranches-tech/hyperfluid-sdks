# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedMailConfigResponse(BaseModel):
    """Managed agent-mail availability (ADR-0027 / PRD-006). Contract with the
    console wizard — keep this exact shape: `enabled` is always present,
    `domain` is the platform mail domain (e.g. `"agents.acme-cloud.eu"`) and
    `null` when managed mail is disabled."""

    enabled: bool
    """True when the platform is configured for managed mailboxes
    (`HF_MAIL_DOMAIN` set on the console)."""

    domain: str | None = None
    """Domain managed mailboxes are provisioned under. `null` iff `enabled`
    is false."""
