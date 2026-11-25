# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .cut_owner import CutOwner
    from .declared_by import DeclaredBy


@dataclasses.dataclass(kw_only=True)
class EdgeCut(BaseModel):
    """A cut declaration (#5723): the object the cut was written to, who owns the
    cut, and why. The cut is what the operator reconciles into a closed path."""

    cut_at: datetime

    declaration: DeclaredBy

    owner: CutOwner

    reason: str

    cut_by: str | None = None
    """Who cut it, for a cut the organization owns. A platform cut does not
    name the administrator to the organization."""
