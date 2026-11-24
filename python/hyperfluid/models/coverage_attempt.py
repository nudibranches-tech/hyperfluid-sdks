# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .attempt_status import AttemptStatus
    from .local_check import LocalCheck


@dataclasses.dataclass(kw_only=True)
class CoverageAttempt(BaseModel):
    """The `CoverageAttempt` object."""

    agent_id: str

    local_checks: list[LocalCheck]

    reassignment_reason: str

    result_fingerprints: list[str]

    reviewed_paths: list[str]

    status: AttemptStatus

    unresolved: list[str]

    wave: int
