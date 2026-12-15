# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .needs_choice import NeedsChoice
    from .proposal_kind import ProposalKind
    from .proposed_edit_view import ProposedEditView
    from .upgrade_edit import UpgradeEdit


@dataclasses.dataclass(kw_only=True)
class ProposalView(BaseModel):
    """The proposal of a Change, as the person reads it."""

    at: datetime

    edits: list[ProposedEditView]

    instruction: str

    issues: list[str]
    """Why some edits no longer apply to the branch (it moved since they were drafted)."""

    kind: ProposalKind

    on_behalf_of: UUID
    """Drafted by the Builder on behalf of this person."""

    summary: str
    """The Builder's sentence about its edits ("I propose…")."""

    version: str
    """Its edits and upgrade, in a word: sent back as `version` to keep the whole proposal."""

    from_run: UUID | None = None
    """The run whose gaps it proposes: no person asked for it, the Builder found what the Spec
    lacked for that run's Tasks. Absent for an instruction's proposal."""

    needs_choice: NeedsChoice | None = None

    upgrade: UpgradeEdit | None = None
