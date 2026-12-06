# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_kind import ChannelKind
    from .channel_test_dto import ChannelTestDto
    from .matrix_channel_dto import MatrixChannelDto


@dataclasses.dataclass(kw_only=True)
class NotificationChannelDto(BaseModel):
    """The `NotificationChannelDto` object."""

    created_at: datetime

    enabled: bool

    id: UUID

    kind: ChannelKind

    name: str

    recipients: list[str]
    """Email channels only. Empty means "the organization's admins"."""

    updated_at: datetime

    last_test: ChannelTestDto | None = None

    matrix: MatrixChannelDto | None = None

    url_masked: str | None = None
    """Webhook channels only, and deliberately truncated — the full URL is a
    credential."""
