# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Platform(BaseModel):
    """An OS/architecture pair. Shared with the registry read views
    ([`TagResponse`](crate::hf_console::inbound::http::handlers::registry_views::TagResponse)`::platforms`)
    — a single `Platform` DTO rather than a second one per consumer."""

    arch: str

    os: str
