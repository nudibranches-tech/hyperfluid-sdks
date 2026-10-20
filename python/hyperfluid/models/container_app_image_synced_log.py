# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerAppImageSyncedLog(BaseModel):
    """Audit payload for an image a Git source rolled out. Written by the console
    when it resolves the change, so the actor is the platform (`oauth_id` nil);
    the person behind it is the commit author, as the provider reports it."""

    container_app_id: UUID

    image: str

    repository: str
    """`<provider>:<repository>`."""

    resource_id: str
    """`<harbor_slug>/<app_slug>`, named `resource_id` so the audit-log API's
    `event->'data'->>'resource_id'` filter reaches this event."""

    revision: str

    commit_author: str | None = None

    git_ref: str | None = None
    """Branch, or the tag the pattern selected."""

    previous_image: str | None = None
    """Image reference that ran before, `None` for the first sync."""
