# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .channel_kind import ChannelKind


@dataclasses.dataclass(kw_only=True)
class ChannelBody(BaseModel):
    """The `ChannelBody` object."""

    kind: ChannelKind

    name: str

    enabled: bool | None = None

    recipients: list[str] | None = None

    url: str | None | Unset = UNSET
    """Webhook kinds only, rejected for email. Required on create; on update,
    omitting it keeps the stored URL — reads never return it in full, so a
    caller cannot echo it back."""
