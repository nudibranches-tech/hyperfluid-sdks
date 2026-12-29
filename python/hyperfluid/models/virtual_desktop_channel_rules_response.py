# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_ceiling_view import ChannelCeilingView
    from .channel_rule_view import ChannelRuleView
    from .effective_channels_view import EffectiveChannelsView


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopChannelRulesResponse(BaseModel):
    """The answer of `GET` and `PUT …/virtual-desktops/channel-rules`."""

    ceiling: ChannelCeilingView

    effective: EffectiveChannelsView

    revision: int
    """The stored rule's revision, which grows with every change: a `PUT`
    sends back the one its form was loaded from. 0 when the organization
    has no stored rule."""

    rule: ChannelRuleView

    updated_at: datetime | None = None

    updated_by: str | None = None
    """`user:<uuid>` or `service_account:<uuid>`. Only for a caller with
    `organization:update`."""
