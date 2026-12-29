# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AppTemplateResponse(BaseModel):
    """The `AppTemplateResponse` object."""

    created_at: datetime

    id: UUID

    name: str

    singleton: bool
    """Run-once: at most one instance of this template may exist per environment."""

    spec: t.Any

    tags: list[str]

    updated_at: datetime

    version: str

    deprecated: bool | None = None
    """Retired version: existing instances keep it, new ones are refused."""

    description: str | None = None

    display_name: str | None = None

    icon: str | None = None

    license: str | None = None

    maintainer: str | None = None

    source_url: str | None = None
