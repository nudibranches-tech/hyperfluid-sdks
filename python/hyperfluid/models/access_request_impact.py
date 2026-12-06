# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .eligibility_basis import EligibilityBasis
    from .extension_chain import ExtensionChain
    from .holders_summary import HoldersSummary
    from .impact_key import ImpactKey
    from .impact_scope import ImpactScope
    from .planned_write import PlannedWrite
    from .rule_summary import RuleSummary
    from .service_account_impact import ServiceAccountImpact
    from .target_summary import TargetSummary


@dataclasses.dataclass(kw_only=True)
class AccessRequestImpact(BaseModel):
    """What approving a request would do, and what the viewer needs to know to
    decide it."""

    impact_hash: str
    """A digest of the request and of everything above that a decision rests
    on, as this viewer is shown it. A decider sends it back with the
    decision; the decision is refused (`IMPACT_CHANGED`) when what the
    request says or what it would do is no longer what produced it. The
    time-relative end of a planned write and the names of the holders are
    left out: they move without the request changing."""

    keys: list[ImpactKey]

    requester_holds_role: bool
    """A `role_change` of a role the requester holds themselves: the change
    widens their own access too."""

    role_grew_since_asked: bool
    """The role gained a permission that makes the request sensitive since it
    was opened."""

    roles_are_live: bool
    """The request is for a role: later edits of the role apply to the
    requester."""

    rule: RuleSummary

    scope: ImpactScope

    tag_counts: dict[str, int]
    """The risk tags of the keys the requester does not hold yet, counted."""

    writes: list[PlannedWrite]
    """Empty once the request is no longer open."""

    eligibility_basis: EligibilityBasis | None = None

    extension: ExtensionChain | None = None

    holders_here: HoldersSummary | None = None

    reciprocity_30d: int | None = None
    """How many of the viewer's own requests the requester approved in the last
    30 days. Only for a viewer who can decide."""

    service_account: ServiceAccountImpact | None = None

    step_up_max_age_secs: int | None = None
    """How recent the decider's login must be for a decision, in seconds
    (`STEP_UP_REQUIRED` otherwise). Absent when the platform asks nothing."""

    target_today: TargetSummary | None = None
