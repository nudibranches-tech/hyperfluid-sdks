# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowUiPermissionsResponse(BaseModel):
    """The last sync of IAM grants onto the environment's Keycloak roles. The
    operator re-runs it on every reconcile (at least every 5 minutes), so a
    grant change reaches Airflow within that delay."""

    unresolved_principals: int
    """Principals granted in IAM with no account in the organization's realm
    yet (they have never signed in); they get their access on a later sync."""

    applied_revision: str | None = None
    """Revision of the grants now applied in Keycloak — equal to the
    `revision` of the internal `ui-permissions` read at that time."""

    error: str | None = None
    """Why the last sync failed; absent when it succeeded."""

    synced_at: str | None = None
    """When the last successful sync ran (RFC 3339)."""
