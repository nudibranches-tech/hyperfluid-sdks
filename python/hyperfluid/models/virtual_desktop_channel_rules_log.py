# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_channel_rule_state import VirtualDesktopChannelRuleState
    from .virtual_desktop_channel_rules_outcome import VirtualDesktopChannelRulesOutcome


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopChannelRulesLog(BaseModel):
    """Audit payload for a change of an organization's virtual desktop channel
    rule. The actor is the enclosing request's `oauth_id`."""

    actor: str
    """The caller as `user:<uuid>` or `service_account:<uuid>`."""

    after: VirtualDesktopChannelRuleState

    organization_id: UUID

    before: VirtualDesktopChannelRuleState | None = None

    outcome: VirtualDesktopChannelRulesOutcome | None = None
