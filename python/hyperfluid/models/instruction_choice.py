# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .choice_need import ChoiceNeed
    from .needed_approval import NeededApproval


@dataclasses.dataclass(kw_only=True)
class InstructionChoice(BaseModel):
    """One way the Builder offers to go ("Use the institute's model"), with what it would need
    approved."""

    approvals: list[NeededApproval]
    """An estimate: the approvals the resources in `needs` would add to the version's under the
    catalog's rules, as they read now; empty: none expected. The gate of "Put in use" reads the
    version the instruction actually writes."""

    label: str
    """A few words the person picks it by."""

    later: bool
    """Leave it for a later version: nothing changes now."""

    needs: list[ChoiceNeed]
    """The resources it would add, as the Builder said; what its instruction ends up writing may
    differ."""

    verdict: list[str]
    """The same estimate in the requester's words ("Needs the administrators: Apps that use an AI
    model are checked by the administrators."); empty: no approval expected."""

    instruction: str | None = None
    """The instruction it sends to the Builder, word for word, as picking it sends it: show it
    before the person picks. Absent for a "not now" choice."""
