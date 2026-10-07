# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RestrictionEvaluationResult(BaseModel):
    """Result of evaluating a single contextual restriction."""

    restriction_id: UUID

    restriction_name: str

    satisfied: bool
    """Whether the user satisfied the requirement."""

    triggered: bool
    """Whether the restriction was triggered (data matched selector)."""

    reason: str | None = None
    """Human-readable explanation."""
