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
    """Id of the approver who retried it: a user id, or a platform administrator's identity
    subject. Nil only when that subject is not a UUID."""
