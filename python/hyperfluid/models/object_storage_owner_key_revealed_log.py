# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectStorageOwnerKeyRevealedLog(BaseModel):
    """Audit payload for the reveal of an object-storage owner key through the console. The actor is
    the enclosing request's `oauth_id`."""

    secret_id: UUID
    """Secret-Manager id of the revealed entry."""

    harbor_id: UUID | None = None
    """The environment the key belongs to. Absent when the key does not say: the reveal is still
    recorded."""
