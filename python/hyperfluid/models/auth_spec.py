# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .auth_provider import AuthProvider, AuthProviderParam
    from .oidc_client_kind import OidcClientKind, OidcClientKindLiteral


@dataclasses.dataclass(kw_only=True)
class AuthSpec(BaseModel):
    """OIDC authentication for a container app."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "callback_paths": "callbackPaths",
        "client_kind": "clientKind",
        "extra_redirect_uris": "extraRedirectUris",
    }

    callback_paths: list[str] | None = None
    """Paths the identity provider may redirect back to, on each of the app's
    hostnames (e.g. `/auth/callback`). Empty = any path on the app's own
    hostnames."""

    client_kind: OidcClientKind | None = None

    enabled: bool | None = None
    """Whether the platform provisions an OIDC client for this app."""

    extra_redirect_uris: list[str] | None = None
    """Absolute redirect URIs accepted on top of the app's hostnames, e.g. a
    local development callback."""

    provider: AuthProvider | None = None


class AuthSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`AuthSpec` as a dict, keyed by its JSON names: methods take either."""

    callbackPaths: list[str]
    """Paths the identity provider may redirect back to, on each of the app's
    hostnames (e.g. `/auth/callback`). Empty = any path on the app's own
    hostnames."""

    clientKind: OidcClientKind | OidcClientKindLiteral

    enabled: bool
    """Whether the platform provisions an OIDC client for this app."""

    extraRedirectUris: list[str]
    """Absolute redirect URIs accepted on top of the app's hostnames, e.g. a
    local development callback."""

    provider: AuthProvider | AuthProviderParam | None
