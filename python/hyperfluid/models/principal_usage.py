# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrincipalUsage(BaseModel):
    """Token totals grouped by principal. `principal_type` is `"api_key"` |
    `"service_account"` | `"user"` | `"unknown"`; `principal_id` is the
    principal's console DB row id (or `"unknown"`). `name` is `None` for the
    unknown sentinel or a principal that has since been deleted; `key_prefix` is
    populated for API-key principals only."""

    audio_seconds: int
    """Seconds of audio this principal sent in the window."""

    decisions: int
    """Decisions this principal asked in the window."""

    input_tokens: int

    output_tokens: int

    principal_id: str

    principal_type: str

    request_count: int

    key_prefix: str | None = None

    name: str | None = None
