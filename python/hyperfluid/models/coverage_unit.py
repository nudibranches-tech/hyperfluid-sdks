# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .canonical_refs import CanonicalRefs
    from .coverage_attempt import CoverageAttempt
    from .coverage_status import CoverageStatus
    from .excluded_block import ExcludedBlock
    from .local_check import LocalCheck
    from .prior_status import PriorStatus


@dataclasses.dataclass(kw_only=True)
class CoverageUnit(BaseModel):
    """The `CoverageUnit` object."""

    attack_class: str

    attempts: list[CoverageAttempt]

    boundary: str

    canonical_refs: CanonicalRefs

    coverage_id: str

    excluded_blocks: list[ExcludedBlock]

    local_checks: list[LocalCheck]

    prior_status: PriorStatus

    result_fingerprints: list[str]

    reviewed_paths: list[str]

    selected_companion_blocks: list[str]

    starting_paths: list[str]

    status: CoverageStatus

    subsystem: str

    surface: str

    unresolved: list[str]

    wave: int

    agent_id: str | None = None
    """Required, `null` when unassigned."""

    hardening: list[str] | None = None
    """The parent's bookkeeping of hunter hardening notes (`HUNTING.md`)."""

    lifecycle: str | None = None

    ordinary_attack_class_block: str | None = None
    """Required, `null` when no ordinary block applies."""
