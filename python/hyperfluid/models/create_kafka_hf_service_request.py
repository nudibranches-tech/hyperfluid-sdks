# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateKafkaHfServiceRequest(BaseModel):
    """The `CreateKafkaHFServiceRequest` object."""

    name: str

    broker_replicas: int | None = None

    cpu_limit: str | None | Unset = UNSET

    cpu_request: str | None | Unset = UNSET

    description: str | None = None

    memory_limit: str | None | Unset = UNSET

    memory_request: str | None | Unset = UNSET

    min_insync_replicas: int | None = None

    replication_factor: int | None = None

    schema_registry_enabled: bool | None = None

    storage_size_gb: int | None = None

    volume_backend: str | None | Unset = UNSET
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers'
    volumes sit on. Absent, the platform resolves the default when the
    cluster is reconciled and nothing is stored in the KafkaHFService spec.
    `403` when the backend is not granted to the environment, `422` when it
    is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""


class _CreateKafkaHfServiceRequestParamRequired(t.TypedDict):
    name: str


class CreateKafkaHfServiceRequestParam(
    _CreateKafkaHfServiceRequestParamRequired, total=False
):
    """The JSON of :class:`CreateKafkaHfServiceRequest` as a dict, keyed by its JSON names: methods take either."""

    broker_replicas: int

    cpu_limit: str | None

    cpu_request: str | None

    description: str

    memory_limit: str | None

    memory_request: str | None

    min_insync_replicas: int

    replication_factor: int

    schema_registry_enabled: bool

    storage_size_gb: int

    volume_backend: str | None
    """Volume backend (a `VolumeBackend` id, from
    `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers'
    volumes sit on. Absent, the platform resolves the default when the
    cluster is reconciled and nothing is stored in the KafkaHFService spec.
    `403` when the backend is not granted to the environment, `422` when it
    is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""
