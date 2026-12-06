# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sponsored_access_removed_log import SponsoredAccessRemovedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSponsoredAccessRemovedVariant(BaseModel):
    """Request-born access of a service account was removed because its sponsor does not hold it."""

    data: SponsoredAccessRemovedLog

    type: t.Literal["sponsored_access_removed"] = "sponsored_access_removed"
