# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InventoryCounts(BaseModel):
    """How many lines answer each question, over the lines the environment and
    principal filters keep, whatever the filter of the page."""

    changed_without_request: int

    direct_outside_groups: int

    ending_in_7_days: int

    roles_changed_since_request: int

    sensitive_holders: int
