# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RuleRef(BaseModel):
    """A rule at the version it was evaluated in: what the audit trail of an apply or a Production
    pin records, so that a rule switched off then on around it shows."""

    rule_id: UUID

    rule_version: int
