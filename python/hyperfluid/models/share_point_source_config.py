# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class SharePointSourceConfig(BaseModel):
    """SharePoint source configuration.

    The connector authenticates as an Entra ID (Azure AD) **application**, not as
    a user: the client-credentials grant against the tenant's token endpoint,
    exchanged for a Microsoft Graph token. That is the only shape that survives
    an unattended nightly run, since it involves no refresh token to expire and
    no user whose password rotation stops the pipeline.

    The app registration needs the `Sites.Read.All` application permission with
    tenant admin consent — or, better scoped, `Sites.Selected` plus a per-site
    grant on just the libraries being ingested."""

    client_id: str
    """Application (client) ID of the app registration."""

    site_url: str
    """The site to read, as its browser URL:
    `https://contoso.sharepoint.com/sites/Documents`.

    Taken as a URL rather than a Graph site id because the URL is what a user
    can copy out of their address bar, and the id is what no one can find.
    The connector resolves one to the other at run time."""

    tenant_id: str
    """Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`)."""

    client_secret: str | None = None
    """The application's client secret, as a literal.

    Optional, and mutually exclusive with `client_secret_secret`: exactly one
    of the two is required. Present at all only so a caller with no secret
    manager entry can still create a connector; the reference form is the one
    the console sends, and the only one that keeps the credential out of the
    pipeline document."""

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
    `https://contoso.sharepoint.com/sites/Documents`.

    Taken as a URL rather than a Graph site id because the URL is what a user
    can copy out of their address bar, and the id is what no one can find.
    The connector resolves one to the other at run time."""

    tenant_id: str
    """Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`)."""


class SharePointSourceConfigParam(_SharePointSourceConfigParamRequired, total=False):
    """The JSON of :class:`SharePointSourceConfig` as a dict, keyed by its JSON names: methods take either."""

    client_secret: str | None
    """The application's client secret, as a literal.

    Optional, and mutually exclusive with `client_secret_secret`: exactly one
    of the two is required. Present at all only so a caller with no secret
    manager entry can still create a connector; the reference form is the one
    the console sends, and the only one that keeps the credential out of the
    pipeline document."""

    client_secret_secret: SecretRef | SecretRefParam | None

    drive_name: str | None
    """Document library to ingest, by its display name ("Documents", "Dossiers
    patients"). Omit it for the site's default library."""

    prefix: str | None
    """Folder path within the library, e.g. `"Imagerie/2026"`. Omit it for the
    whole library."""
