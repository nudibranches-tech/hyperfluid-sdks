# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ending_access_ref import EndingAccessRef


@dataclasses.dataclass(kw_only=True)
class AccessRequestSummary(BaseModel):
    """What the top-bar button of a member shows. Counts only: nothing here names a
    requester, a reason or an approver."""

    ending_soon: list[EndingAccessRef]
    """Access written by the caller's requests that ends within 7 days, soonest
    first."""

    mine_open: int
    """Requests the caller opened that are not finished."""

    to_review: int
    """Open requests of other members the caller could decide."""

    to_review_closing_soon: int
    """Of those, the ones that expire within 48 hours."""

    to_review_hidden_need_owner: int
    """Open requests on a scope the caller can grant on (`grant:create`
    covering it) that they are not eligible to decide, so someone with more
    access has to. Zero for a caller who cannot grant there; never names
    that someone."""

    to_review_sensitive: int
    """Of those, the ones under the stricter rule of sensitive access."""

    mine_updated_at: datetime | None = None
    """When any request the caller opened last changed: the console compares it
    with the last time they looked."""
