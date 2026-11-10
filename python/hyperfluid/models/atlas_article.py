# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_verification import AtlasVerification


@dataclasses.dataclass(kw_only=True)
class AtlasArticle(BaseModel):
    """The `AtlasArticle` object."""

    capability_ids: list[str]

    id: str

    kind: str

    locale: str

    path: str

    personas: list[str]

    reading_minutes: int

    related: list[str]

    services: list[str]

    source_paths: list[str]

    summary: str

    title: str

    verification: AtlasVerification

    markdown: str

    aliases: list[str] | None = None

    route_refs: list[str] | None = None
