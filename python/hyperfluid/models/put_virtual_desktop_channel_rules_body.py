# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_limits import ChannelLimits, ChannelLimitsParam
    from .channel_right import ChannelRight, ChannelRightLiteral


@dataclasses.dataclass(kw_only=True)
class PutVirtualDesktopChannelRulesBody(BaseModel):
    """The body of `PUT …/virtual-desktops/channel-rules`: the rights the
    organization allows (grant names) and its limits. Replaces the rule."""

    revision: int
    """The `revision` of the answer the administrator's form was loaded from.
    When the stored rule is no longer that one, nothing is written (`409`
    `CHANNEL_RULE_CHANGED`)."""

    rights: t.Sequence[ChannelRight | ChannelRightLiteral]
    """Rights to allow; read as names so an unknown one answers
    `CHANNEL_RULE_INVALID`."""

    limits: ChannelLimits | ChannelLimitsParam | None = None


class _PutVirtualDesktopChannelRulesBodyParamRequired(t.TypedDict):
    revision: int
    """The `revision` of the answer the administrator's form was loaded from.
    When the stored rule is no longer that one, nothing is written (`409`
    `CHANNEL_RULE_CHANGED`)."""

    rights: t.Sequence[ChannelRight | ChannelRightLiteral]
    """Rights to allow; read as names so an unknown one answers
    `CHANNEL_RULE_INVALID`."""


class PutVirtualDesktopChannelRulesBodyParam(
    _PutVirtualDesktopChannelRulesBodyParamRequired, total=False
):
    """The JSON of :class:`PutVirtualDesktopChannelRulesBody` as a dict, keyed by its JSON names: methods take either."""

    limits: ChannelLimits | ChannelLimitsParam
