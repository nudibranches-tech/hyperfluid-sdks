# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AppUsageRef(BaseModel):
    """Reference to a ContainerApp that has a custom domain under this apex."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "container_app_id": "containerAppId",
    }

    fqdn: str
    """Specific FQDN under this apex declared on the ContainerApp's `customDomains`."""

    name: str
    """Slug of the container app."""

    container_app_id: UUID | None = None
    """Console id of the container app. Absent until the platform has registered it."""
