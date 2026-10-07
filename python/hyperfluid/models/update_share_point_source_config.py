# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef


@dataclasses.dataclass(kw_only=True)
class UpdateSharePointSourceConfig(BaseModel):
    """[`SharePointSourceConfig`], loosened for an update: the credential pair is
    optional (omit both to keep the existing one) instead of exactly one being
    required."""

    client_id: str
    """Application (client) ID of the app registration."""

    site_url: str
    """The site to read, as its browser URL."""

    tenant_id: str
    """Entra ID tenant, as a GUID or a verified domain."""

    client_secret: str | None | Unset = UNSET
    """A new client secret, as a literal. Mutually exclusive with
    `client_secret_secret`; omit both to keep the credential this
    connector already has."""

    client_secret_secret: SecretRef | None | Unset = UNSET

    drive_name: str | None | Unset = UNSET
    """Document library to ingest. Omit for the site's default library."""

    prefix: str | None | Unset = UNSET
    """Folder path within the library. Omit for the whole library."""
