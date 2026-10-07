# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateKafkaHfServiceRequest(BaseModel):
    """The `UpdateKafkaHFServiceRequest` object."""

    broker_replicas: int | None | Unset = UNSET

    cpu_limit: str | None | Unset = UNSET

    cpu_request: str | None | Unset = UNSET

    description: str | None | Unset = UNSET

    memory_limit: str | None | Unset = UNSET

    memory_request: str | None | Unset = UNSET

    min_insync_replicas: int | None | Unset = UNSET

    replication_factor: int | None | Unset = UNSET

    schema_registry_enabled: bool | None | Unset = UNSET

    storage_size_gb: int | None | Unset = UNSET
