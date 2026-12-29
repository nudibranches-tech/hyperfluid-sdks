# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class SharePointSourceConfig(BaseModel):
    """SharePoint source configuration."""

    client_id: str
    """Application (client) ID of the app registration."""

    site_url: str
    """The site to read, as its browser URL:
    `https://contoso.sharepoint.com/sites/Documents`."""

    tenant_id: str
    """Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`)."""

    client_secret: str | None = None
    """The application's client secret, as a literal."""

    client_secret_secret: SecretRef | None = None

    drive_name: str | None = None
    """Document library to ingest, by its display name ("Documents", "Dossiers
    patients"). Omit it for the site's default library."""

    prefix: str | None = None
    """Folder path within the library, e.g. `"Imagerie/2026"`. Omit it for the
    whole library."""


class _SharePointSourceConfigParamRequired(t.TypedDict):
    client_id: str
    """Application (client) ID of the app registration."""

    site_url: str
    """The site to read, as its browser URL:
    `https://contoso.sharepoint.com/sites/Documents`."""

    tenant_id: str
    """Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`)."""


class SharePointSourceConfigParam(_SharePointSourceConfigParamRequired, total=False):
    """The JSON of :class:`SharePointSourceConfig` as a dict, keyed by its JSON names: methods take either."""

    client_secret: str | None
    """The application's client secret, as a literal."""

    client_secret_secret: SecretRef | SecretRefParam | None

    drive_name: str | None
    """Document library to ingest, by its display name ("Documents", "Dossiers
    patients"). Omit it for the site's default library."""

    prefix: str | None
    """Folder path within the library, e.g. `"Imagerie/2026"`. Omit it for the
    whole library."""
