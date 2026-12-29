# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_item_reviewed_log import EgressItemReviewedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressItemReviewedVariant(BaseModel):
    """A reviewer accepted, refused or escalated a proposed egress destination."""

    data: EgressItemReviewedLog

    type: t.Literal["egress_item_reviewed"] = "egress_item_reviewed"
