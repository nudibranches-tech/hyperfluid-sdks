# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_connection_action import ArgocdConnectionAction


@dataclasses.dataclass(kw_only=True)
class ArgocdConnectionChangedLog(BaseModel):
    """The organization admin created, changed or removed the Argo CD connection.
    `resource_id` is the organization id."""

    abandoned_records: int
    """Open pause and revision records the request closed as `abandoned`."""

    action: ArgocdConnectionAction

    actor: UUID
    """The caller's validated Keycloak subject."""

    organization_id: UUID

    project: str

    resource_id: str

    token_rotated: bool
    """Whether the request carried a new token (never the token itself)."""

    url_host: str
    """Host (and port) of the Argo CD URL, nothing else of it."""
