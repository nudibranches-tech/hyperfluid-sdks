# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .coverage_status import CoverageStatus
    from .coverage_unit import CoverageUnit


@dataclasses.dataclass(kw_only=True)
class RedTeamCoverageUnitResponse(BaseModel):
    """The `RedTeamCoverageUnitResponse` object."""

    coverage_id: str

    status: CoverageStatus

    unit: CoverageUnit
