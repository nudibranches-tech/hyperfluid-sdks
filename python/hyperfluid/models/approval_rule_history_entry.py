# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_rule_key import ApprovalRuleKey
    from .person_name import PersonName


@dataclasses.dataclass(kw_only=True)
class ApprovalRuleHistoryEntry(BaseModel):
    """One applied change of an approval rule."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    applied_at: datetime

    approvals: int
    """Approvals the change carried."""

    rule_key: ApprovalRuleKey

    to: int

    approvers: list[PersonName] | None = None
    """Who approved; same rule."""

    from_: int | None = None
    """The count before; absent when it was not recorded."""

    requester: PersonName | None = None
