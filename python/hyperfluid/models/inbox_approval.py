# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approver import Approver
    from .gate_item import GateItem
    from .version_changes import VersionChanges
    from .ygg_rule_condition import YggRuleCondition


@dataclasses.dataclass(kw_only=True)
class InboxApproval(BaseModel):
    """The approval a row asks of the caller: one rule the catalog's rules fire on a version in
    review (or on a release, for its Production pin), at the version of the rule and on the subject
    the approval binds to."""

    approver: Approver

    condition: YggRuleCondition

    items: list[str]
    """What the version brings that made the rule fire (the models, the resources...)."""

    others: list[GateItem]
    """The other approvals the same version needs, given separately, met or not. On an
    `approve_version` row, the ones still missing only."""

    reason: str
    """Why the rule asks, as the organization wrote it."""

    rule_id: UUID

    rule_version: int

    subject_hash: str
    """What the approval binds to: send it back with the approval or the refusal."""

    changes: VersionChanges | None = None
