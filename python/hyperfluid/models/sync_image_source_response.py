# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .downgrade_offer import DowngradeOffer


@dataclasses.dataclass(kw_only=True)
class SyncImageSourceResponse(BaseModel):
    """The `SyncImageSourceResponse` object."""

    requested_at: str
    """Identifies the sync request, compared with `lastObservedSyncRequestedAt` to know that it was
    handled."""

    downgrade_available: DowngradeOffer | None = None
