# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestRetriedLog(BaseModel):
    """An approver put a request that failed to apply back in the queue of the
    apply job. The apply that follows is audited on its own."""

    organization_id: UUID

    request_id: UUID

    retried_by: UUID
    """`users.id` of the approver who retried it; for a platform administrator,
    their Keycloak subject (the platform realm has no `users` row), nil only
    when the subject is not a UUID."""
