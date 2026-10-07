# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_key import PermissionKey


@dataclasses.dataclass(kw_only=True)
class AccessCheckResult(BaseModel):
    """The verdict for one checked pair (echoed back so the client can map results)."""

    action: PermissionKey

    allowed: bool

    resource_id: str
