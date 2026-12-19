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

    data_tags: list[str] | None = None
    """The data tags bound to the key at creation (ADR-0098). Fixed for the
    life of the key."""

    default_lane: str | None = None
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none."""

    effective_max_llm_rpm: int | None = None
    """What the gateway enforces: the tighter of the two above, per axis."""

    effective_max_llm_tpm: int | None = None

    expires_at: datetime | None = None

    harbor_id: UUID | None = None
    """The environment the key is bound to (ADR-0084 D14). Absent: the key
    counts under the `unassigned` environment."""

    last_used_at: datetime | None = None

    managed: bool | None = None
    """The platform minted this key and finds it again by its name (a
    workstation's, an agent's, a pipeline's...): the name cannot be changed."""

    max_llm_rpm: int | None = None
    """This organization's own ceilings for this key (ADR-0040), editable here."""

    max_llm_tpm: int | None = None

    month_tokens: int | None = None
    """The organization's own month budget on this key, in counted tokens."""

    off_peak_only: bool | None = None
    """The key is refused outside the off-peak windows. The key's own flag: a
    pipeline's restriction, which a tenant cannot change, is not shown here."""

    owner_name: str | None = None
    """The creator's name on the organization listing; `None` there when no
    member of the organization holds that subject or has a name, and on
    every other response."""

    personal: bool | None = None
    """A personal key acts for its creator: its traffic also counts against
    their user token budget. An organization key is limited on its own."""

    platform_max_llm_rpm: int | None = None
    """The platform admin's cap on this key. Read-only for the tenant, and
    shown rather than hidden: a key silently capped below what its owner
    set would produce refusals nobody in the org could explain."""

    platform_max_llm_tpm: int | None = None

    slot_tokens: int | None = None
    """The organization's own slot budget on this key, in counted tokens."""
