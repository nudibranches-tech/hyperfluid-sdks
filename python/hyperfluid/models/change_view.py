# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .apply_view import ApplyView
    from .approvable import Approvable
    from .build_view import BuildView
    from .change import Change
    from .change_event_view import ChangeEventView
    from .item_delta import ItemDelta
    from .plan_scope import PlanScope
    from .plan_view import PlanView
    from .preview_view import PreviewView
    from .proposal_view import ProposalView
    from .release_ref import ReleaseRef
    from .release_summary import ReleaseSummary
    from .run_view import RunView
    from .spec_file import SpecFile
    from .ygg_approval_view import YggApprovalView
    from .ygg_next_action import YggNextAction


@dataclasses.dataclass(kw_only=True)
class ChangeView(BaseModel):
    """The `ChangeView` object."""

    also: list[YggNextAction]
    """Other roles' open work that can go on in parallel (S5)."""

    approvals: list[YggApprovalView]

    behind: bool
    """`main` has commits the branch lacks: bring the Change up to date before it merges."""

    blockers: list[str]
    """What stops putting the version in use now, as `GET …/readiness` lists it: `not_in_review`,
    `approvals_pending` and who must agree, `build_missing`, `invariant_failed: I3`… Empty once
    Apply (or Ship) would be accepted, and for an applied or closed Change."""

    can_approve: list[Approvable]

    can_merge: bool
    """What the Change itself holds for Apply to be offered: its Plan, its Spec and its invariants
    (the approvals among them), whatever its Build."""

    change: Change

    deltas: list[ItemDelta]
    """What the Change adds, modifies and removes in the Spec, by item."""

    events: list[ChangeEventView]
    """What happened to the Change, the oldest first (its activity, read-only): who did what, the
    platform's steps and the AI's on behalf of a person."""

    files: list[SpecFile]
    """The Spec files at the head of the branch."""

    issues: list[str]
    """Everything wrong in the Spec files of the branch."""

    next: YggNextAction

    runs: list[RunView]
    """The Builder's runs, the newest first."""

    scope: PlanScope

    apply: ApplyView | None = None

    build: BuildView | None = None

    code_fingerprint: str | None = None
    """The Change's code fingerprint (ADR-0060 D13.4), part of what a rule approval binds to; `None`
    once the Change is applied or closed."""

    live_in: ReleaseRef | None = None

    plan: PlanView | None = None

    pr_url: str | None = None
    """The forge's page for the Change."""

    preview: PreviewView | None = None

    proposal: ProposalView | None = None

    release: ReleaseSummary | None = None
