# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AppInstanceResponse(BaseModel):
    """The `AppInstanceResponse` object."""

    components: t.Any

    created_at: datetime

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    parameters: t.Any

    phase: str

    slug: str

    tags: list[str]

    template_name: str

    template_version: str

    updated_at: datetime

    description: str | None = None
