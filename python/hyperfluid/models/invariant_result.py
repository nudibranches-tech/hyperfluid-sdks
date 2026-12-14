# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invariant_finding import InvariantFinding
    from .invariant_id import InvariantId
    from .invariant_status import InvariantStatus
    from .skip_reason import SkipReason


@dataclasses.dataclass(kw_only=True)
class InvariantResult(BaseModel):
    """The `InvariantResult` object."""

    findings: list[InvariantFinding]

    id: InvariantId

    status: InvariantStatus

    reason: SkipReason | None = None
