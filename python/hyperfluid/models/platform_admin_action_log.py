# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PlatformAdminActionLog(BaseModel):
    """Audit payload for a cockpit mutation. `actor` is the platform admin's
    validated token subject (`sub`); the email, when the token carries one, is
    beside it in `actor_email`. Rows written before `actor_email` existed hold
    the email (or the subject) in `actor` and no `actor_email`, and so do the rows of the
    internal CVE policy routes until #5896; `action` is a stable machine key
    (`quota_profile_assigned`, `custom_limits_updated`, `feature_override_set`,
    `feature_override_cleared`); `details` carries the action-specific payload
    as string key/values (new plan slug, the limits written, the flag…) —
    stringly-typed so the event enum keeps its `Eq` derive."""

    action: str

    actor: str

    details: dict[str, t.Any]

    actor_email: str | None = None
    """The platform admin's email when the token carries one: informational,
    the IdP lets the user change it."""
