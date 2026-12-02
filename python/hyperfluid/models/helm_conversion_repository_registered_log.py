# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionRepositoryRegisteredLog(BaseModel):
    """Audit payload for a Helm Conversion repository registration (ADR-0072).
    The actor is the enclosing request's `oauth_id`."""

    clone_secret_id: UUID

    default_ref: str

    harbor_id: UUID

    repository_id: UUID

    token_scope: str | None = None
    """`verified` or `unverified`; absent without a write secret."""

    write_secret_id: UUID | None = None
