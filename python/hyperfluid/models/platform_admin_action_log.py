# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PlatformAdminActionLog(BaseModel):
    """Audit payload for a cockpit mutation. `actor` is the platform admin's
    email (fallback: Keycloak sub); `action` is a stable machine key
    (`quota_profile_assigned`, `custom_limits_updated`, `feature_override_set`,
    `feature_override_cleared`); `details` carries the action-specific payload
    as string key/values (new plan slug, the limits written, the flag…) —
    stringly-typed so the event enum keeps its `Eq` derive."""

    action: str

    actor: str

    details: dict[str, t.Any]
