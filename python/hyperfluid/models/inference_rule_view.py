# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inference_rule_source import InferenceRuleSource
    from .security_policy import SecurityPolicy
    from .security_policy_value import SecurityPolicyValue


@dataclasses.dataclass(kw_only=True)
class InferenceRuleView(BaseModel):
    """One inference routing rule of the organization."""

    default_value: SecurityPolicyValue

    own_value: SecurityPolicyValue

    platform_scoped: bool
    """Set for every organization by the platform operator: the organization cannot change it."""

    policy: SecurityPolicy

    requires: list[SecurityPolicy]
    """Rules that must be on for this one to apply."""

    source: InferenceRuleSource

    value: SecurityPolicyValue

    updated_at: datetime | None = None
    """When the organization's value was last set."""

    updated_by: str | None = None
    """Who set the organization's value (an email, or a service account's client id)."""
