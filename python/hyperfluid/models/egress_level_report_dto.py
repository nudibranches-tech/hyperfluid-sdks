# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressLevelReportDto(BaseModel):
    """What reading a level's own list left out."""

    invalid: list[str]
    """Entries that do not validate, or whose expiry cannot be read."""

    missing_platform_rules: list[str]
    """References to a platform rule that does not exist or does not apply."""

    not_covered: list[str]
    """Entries the level above does not cover (they open nothing)."""
