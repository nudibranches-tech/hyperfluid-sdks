# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_pool_spec import UserPoolSpec
    from .user_pool_status import UserPoolStatus


@dataclasses.dataclass(kw_only=True)
class UserPoolView(BaseModel):
    """The `UserPoolView` object."""

    name: str

    spec: UserPoolSpec

    created_at: str | None = None

    status: UserPoolStatus | None = None
