# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .finding_box import FindingBox


@dataclasses.dataclass(kw_only=True)
class DesignFinding(BaseModel):
    """A finding of a check on one render, with the width it was found at."""

    check: str

    message: str

    width: int

    box: FindingBox | None = None

    rule: str | None = None

    selector: str | None = None
