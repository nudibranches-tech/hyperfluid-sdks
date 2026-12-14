# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_pool_client_kind import UserPoolClientKind


@dataclasses.dataclass(kw_only=True)
class UserPoolClientSpec(BaseModel):
    """The `UserPoolClientSpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "pool_ref": "poolRef",
        "post_logout_redirect_uris": "postLogoutRedirectUris",
        "redirect_uris": "redirectUris",
    }

    kind: UserPoolClientKind

    pool_ref: str
    """Name of a `UserPool` in the same namespace."""

    native: bool | None = None
    """`Public` only: a native app (RFC 8252 private-use schemes and loopback)."""

    post_logout_redirect_uris: list[str] | None = None

    redirect_uris: list[str] | None = None
    """Exact redirect URIs."""

    scopes: list[str] | None = None
    """`Machine` only: `management:read` / `management:write` grant access to
    the pool's Management API."""
