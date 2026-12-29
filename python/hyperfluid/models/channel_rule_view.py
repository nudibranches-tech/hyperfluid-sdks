# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_limits import ChannelLimits
    from .channel_right import ChannelRight


@dataclasses.dataclass(kw_only=True)
class ChannelRuleView(BaseModel):
    """An organization's stored rule."""

    limits: ChannelLimits

    rights: list[ChannelRight]
