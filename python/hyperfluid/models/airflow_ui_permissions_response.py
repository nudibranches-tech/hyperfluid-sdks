# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowUiPermissionsResponse(BaseModel):
    """The last sync of access grants onto the environment's Airflow roles. It runs again at least
    every 5 minutes, so a grant change reaches Airflow within that delay."""

    unresolved_principals: int
    """Principals granted in IAM with no account in the organization's realm
    yet (they have never signed in); they get their access on a later sync."""

    applied_revision: str | None = None
    """Revision of the grants Airflow now applies."""

    error: str | None = None
    """Why the last sync failed; absent when it succeeded."""

    synced_at: str | None = None
    """When the last successful sync ran (RFC 3339)."""
