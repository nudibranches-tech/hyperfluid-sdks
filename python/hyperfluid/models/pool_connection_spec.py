# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .connection_preset import ConnectionPreset, ConnectionPresetLiteral


@dataclasses.dataclass(kw_only=True)
class PoolConnectionSpec(BaseModel):
    """The `PoolConnectionSpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "allowed_groups": "allowedGroups",
        "client_id": "clientId",
        "client_secret_name": "clientSecretName",
        "display_name": "displayName",
        "issuer_url": "issuerUrl",
    }

    name: str
    """Stable identifier, part of the callback URL registered at the provider."""

    preset: ConnectionPreset

    allowed_groups: list[str] | None = None
    """`HyperfluidOrganization` only: groups allowed in. Empty = every member."""

    client_id: str | None = None
    """Not used by `HyperfluidOrganization`, whose client the operator manages."""

    client_secret_name: str | None = None
    """Secret Manager secret of the organization holding the client secret,
    resolved by the operator like a container app's env secret reference."""

    display_name: str | None = None
    """Label of the sign-in button. Absent = the preset's name."""

    issuer_url: str | None = None
    """Required for `Oidc`; ignored by presets with a fixed issuer."""

    scopes: str | None = None
    """Space-separated scopes. Absent = the preset's scopes."""


class _PoolConnectionSpecParamRequired(t.TypedDict):
    name: str
    """Stable identifier, part of the callback URL registered at the provider."""

    preset: ConnectionPreset | ConnectionPresetLiteral


class PoolConnectionSpecParam(_PoolConnectionSpecParamRequired, total=False):
    """The JSON of :class:`PoolConnectionSpec` as a dict, keyed by its JSON names: methods take either."""

    allowedGroups: list[str]
    """`HyperfluidOrganization` only: groups allowed in. Empty = every member."""

    clientId: str | None
    """Not used by `HyperfluidOrganization`, whose client the operator manages."""

    clientSecretName: str | None
    """Secret Manager secret of the organization holding the client secret,
    resolved by the operator like a container app's env secret reference."""

    displayName: str | None
    """Label of the sign-in button. Absent = the preset's name."""

    issuerUrl: str | None
    """Required for `Oidc`; ignored by presets with a fixed issuer."""

    scopes: str | None
    """Space-separated scopes. Absent = the preset's scopes."""
