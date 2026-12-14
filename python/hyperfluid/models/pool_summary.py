# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PoolSummary(BaseModel):
    """The `PoolSummary` object."""

    failed_sign_ins_24h: int

    monthly_active_users: int

    passkey_sign_ins_24h: int

    sign_ins_24h: int

    users: int
