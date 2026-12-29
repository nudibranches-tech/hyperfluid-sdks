# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_state import ChannelState


@dataclasses.dataclass(kw_only=True)
class AudioChannelSummary(BaseModel):
    """Sound part of the summary."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "in_": "in",
    }

    in_: ChannelState

    out: ChannelState
