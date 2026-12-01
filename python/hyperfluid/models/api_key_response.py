# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApiKeyResponse(BaseModel):
    """The `ApiKeyResponse` object."""

    created_at: datetime

    created_by: UUID
    """The Keycloak subject of the member who created the key. Only the
    creator may ask for a higher limit on it (ADR-0077,
    `API_KEY_NOT_OWNED`), so the console compares it with the reader's."""

    id: UUID

    key_prefix: str

    name: str

    scopes: list[str]

    effective_max_llm_rpm: int | None = None
    """What the gateway enforces: the tighter of the two above, per axis."""

    effective_max_llm_tpm: int | None = None

    expires_at: datetime | None = None

    last_used_at: datetime | None = None

    max_llm_rpm: int | None = None
    """This organization's own ceilings for this key (ADR-0040), editable here."""

    max_llm_tpm: int | None = None

    platform_max_llm_rpm: int | None = None
    """The platform admin's cap on this key. Read-only for the tenant, and
    shown rather than hidden: a key silently capped below what its owner
    set would produce refusals nobody in the org could explain."""

    platform_max_llm_tpm: int | None = None
