# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_review_decision import EgressReviewDecision


@dataclasses.dataclass(kw_only=True)
class EgressItemReviewedLog(BaseModel):
    """A reviewer of the organization accepted, refused or escalated an item, or
    the cockpit accepted or refused an escalated one."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "list_": "list",
    }

    decision: EgressReviewDecision

    destination: str
    """Display form of the item (`example.com:443/TCP`)."""

    harbor_id: UUID

    item_key: str

    list_: str

    comment: str | None = None
