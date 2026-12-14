# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assignee import Assignee
    from .inbox_approval import InboxApproval
    from .inbox_change import InboxChange
    from .inbox_kind import InboxKind
    from .next_step import NextStep
    from .release_ref import ReleaseRef


@dataclasses.dataclass(kw_only=True)
class InboxItem(BaseModel):
    """One thing that waits on a person."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    kind: InboxKind

    mine: bool
    """The caller is among them."""

    product_id: UUID

    product_name: str

    step: NextStep

    who: list[Assignee]
    """Who must act."""

    approval: InboxApproval | None = None

    change: InboxChange | None = None

    failing_examples: int | None = None
    """The Examples failing, on a `failing` row about the product's Spec."""

    from_: UUID | None = None
    """The person whose step asked for it (who submitted, who put it on Staging…); absent when
    nothing records one."""

    release: ReleaseRef | None = None

    since: datetime | None = None
    """Since when it waits; absent when nothing records it."""
