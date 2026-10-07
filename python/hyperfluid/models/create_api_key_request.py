# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateApiKeyRequest(BaseModel):
    """The `CreateApiKeyRequest` object."""

    name: str

    expires_in_days: int | None | Unset = UNSET

    max_llm_rpm: int | None | Unset = UNSET
    """Optional per-key inference rate ceilings (ADR-0040) — how much of the
    organization's own rate this key may use. Absent = no key-level ceiling;
    the org's ceiling and the platform policy still apply."""

    max_llm_tpm: int | None | Unset = UNSET

    scopes: list[str] | None = None
