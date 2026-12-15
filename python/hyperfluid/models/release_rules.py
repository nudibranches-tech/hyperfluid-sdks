# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .needed_approval import NeededApproval
    from .rule_ref import RuleRef
    from .version_facts import VersionFacts


@dataclasses.dataclass(kw_only=True)
class ReleaseRules(BaseModel):
    """What the Production pin of a release asks under the catalog's rules
    (`GET .../releases/{id}/rules`), against what Production runs."""

    can_approve: list[UUID]
    """The rules of `unmet` the caller may approve on the release now."""

    facts: VersionFacts

    needed: list[NeededApproval]
    """Every approval the release needs, each approver resolved without the writers of what it
    carries."""

    partial: bool
    """The organization's models could not be read (see [`RulesEvaluation::partial`])."""

    rules: list[RuleRef]
    """The rules evaluated, at their versions."""

    subject_hash: str
    """What an approval of the release binds to: send it back with one."""

    unmet: list[NeededApproval]
    """The approvals neither its Changes nor the release itself hold: the pin is refused
    (`rules_not_approved`) until they are given, here or on the Changes."""
