# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_scope import SecretScope
    from .secret_type import SecretType


@dataclasses.dataclass(kw_only=True)
class SecretMetadataResponse(BaseModel):
    """The `SecretMetadataResponse` object."""

    created_at: datetime

    created_by: UUID

    id: UUID

    name: str

    scope: SecretScope

    secret_path: str

    secret_type: SecretType

    tags: list[str]

    updated_at: datetime

    description: str | None = None

    owner_user_id: UUID | None = None
    """Set only for user-scoped secrets: the owning principal's oidc sub, which
    is also the second segment of `name` (`users/<owner_user_id>/<leaf>`)."""
