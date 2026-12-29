# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerAppAuthStatus(BaseModel):
    """Records the OIDC client the platform provisioned for a container app."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "client_id": "clientId",
        "user_pool": "userPool",
    }

    client_id: str
    """`client_id` of the OIDC client this app signs users in with."""

    realm: str
    """Organization realm the client lives in, or the pool id when the app
    signs in through a user pool."""

    user_pool: str | None = None
    """The `UserPool` the app signs in through; absent for the organization
    realm."""
