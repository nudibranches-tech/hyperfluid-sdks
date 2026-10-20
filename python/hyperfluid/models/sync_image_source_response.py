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
    """The `hyperfluid.nudibranches.tech/sync-requested-at` annotation
    written on the ContainerApp."""

    downgrade_available: DowngradeOffer | None = None
