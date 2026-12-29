# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bluewarp_grant import BluewarpGrant
    from .channels_summary import ChannelsSummary


@dataclasses.dataclass(kw_only=True)
class RenewVirtualDesktopBluewarpSessionResponse(BaseModel):
    """The answer of a renewal: a `use: renew` token with the same `sid`, `cnf`,
    `send` and `hid`. `Debug` never prints the token."""

    channels: ChannelsSummary

    expires_at: datetime

    grants: list[BluewarpGrant]

    token: str
