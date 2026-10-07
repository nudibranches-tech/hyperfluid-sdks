# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomDomainHolder(BaseModel):
    """Who holds an FQDN. Identity is filled in only for holders in the caller's own org."""

    same_organization: bool
    """True when the holding app belongs to the caller's organization."""

    app_slug: str | None = None
    """Slug of the holding app. `None` for holders in another organization."""

    container_app_id: UUID | None = None
    """Console id of the holding app. `None` for holders in another organization."""

    harbor_slug: str | None = None
    """Harbor the holding app lives in, needed to link to it. `None` for holders in
    another organization."""
