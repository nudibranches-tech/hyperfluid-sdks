# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ceiling_layer import CeilingLayer
    from .channel_family import ChannelFamily


@dataclasses.dataclass(kw_only=True)
class ChannelFamilyCeiling(BaseModel):
    """One family under the ceiling of the installation and the platform."""

    allowed: bool
    """Both layers offer it: the organization may allow it."""

    family: ChannelFamily

    closed_by: CeilingLayer | None = None
