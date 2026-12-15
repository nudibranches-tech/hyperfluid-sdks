# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_pool_client_spec import UserPoolClientSpec
    from .user_pool_client_status import UserPoolClientStatus


@dataclasses.dataclass(kw_only=True)
class UserPoolClientView(BaseModel):
    """The `UserPoolClientView` object."""

    name: str

    spec: UserPoolClientSpec

    owner_app: str | None = None
    """The container app this client was created for, if any."""

    status: UserPoolClientStatus | None = None
