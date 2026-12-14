# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .finding_box import FindingBox


@dataclasses.dataclass(kw_only=True)
class RenderFinding(BaseModel):
    """One check's finding on one render (UX revision 9.5 "Checks")."""

    check: str
    """`contrast`, `keyboard`, `tokens`, `translations`, `vocabulary`."""

    message: str

    box: FindingBox | None = None

    rule: str | None = None

    selector: str | None = None
