# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_key import PermissionKey


@dataclasses.dataclass(kw_only=True)
class AccessCheckItem(BaseModel):
    """One `(action, resource)` pair to test for the caller."""

    action: PermissionKey

    resource_id: str | None = None
    """Resource scope path / HRN id; empty for an org- or collection-level action."""
