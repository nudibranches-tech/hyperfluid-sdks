# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlCrdSpecResponse(BaseModel):
    """The `ManagedPostgresqlCrdSpecResponse` object."""

    enable_superuser_access: bool

    engine: str

    expose_to_internet: bool

    has_backup: bool

    has_pooler: bool

    instances: int

    storage_size: str

    version: str

    backup_retention: str | None = None

    backup_schedule: str | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    storage_class: str | None = None
