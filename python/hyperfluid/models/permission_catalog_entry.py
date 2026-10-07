# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PermissionCatalogEntry(BaseModel):
    """A row of the permission catalog, as exposed to the management UI."""

    action: str

    id: UUID

    key: str
    """`<resource_type>:<action>`, e.g. `secret:create`."""

    resource_type: str

    description: str | None = None
