# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kafka_authorization_mode_dto import (
        KafkaAuthorizationModeDto,
        KafkaAuthorizationModeDtoLiteral,
    )
    from .kafka_external_access_dto import (
        KafkaExternalAccessDto,
        KafkaExternalAccessDtoParam,
    )
    from .kafka_size_preset_dto import KafkaSizePresetDto, KafkaSizePresetDtoLiteral
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateKafkaHfServiceRequest(BaseModel):
    """Every sizing field is optional: when one is absent, the platform applies the `size` preset, or
    its default without a preset."""

    name: str

    authorization: (
        KafkaAuthorizationModeDto | KafkaAuthorizationModeDtoLiteral | None | Unset
    ) = UNSET

    broker_replicas: int | None | Unset = UNSET

    consumer_lag_metrics: bool | None | Unset = UNSET
    """Deploys the Kafka Exporter for consumer-group lag."""

    cpu_limit: str | None | Unset = UNSET

    cpu_request: str | None | Unset = UNSET

    cruise_control: bool | None | Unset = UNSET

    description: str | None = None

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    external_access: (
        KafkaExternalAccessDto | KafkaExternalAccessDtoParam | None | Unset
    ) = UNSET

    memory_limit: str | None | Unset = UNSET

    memory_request: str | None | Unset = UNSET

    min_insync_replicas: int | None | Unset = UNSET

    replication_factor: int | None | Unset = UNSET

    schema_registry_enabled: bool | None | Unset = UNSET

    size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None | Unset = UNSET

    storage_size_gb: int | None | Unset = UNSET

    tiered_storage: bool | None | Unset = UNSET

    volume_backend: str | None | Unset = UNSET
    """Volume backend (a `VolumeBackend` id, from `GET
    /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the
    platform chooses the default. `403` when the backend is not granted to the environment,
    `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""


class _CreateKafkaHfServiceRequestParamRequired(t.TypedDict):
    name: str


class CreateKafkaHfServiceRequestParam(
    _CreateKafkaHfServiceRequestParamRequired, total=False
):
    """The JSON of :class:`CreateKafkaHfServiceRequest` as a dict, keyed by its JSON names: methods take either."""

    authorization: KafkaAuthorizationModeDto | KafkaAuthorizationModeDtoLiteral | None

    broker_replicas: int | None

    consumer_lag_metrics: bool | None
    """Deploys the Kafka Exporter for consumer-group lag."""

    cpu_limit: str | None

    cpu_request: str | None

    cruise_control: bool | None

    description: str

    egress: WorkloadEgress | WorkloadEgressParam | None

    external_access: KafkaExternalAccessDto | KafkaExternalAccessDtoParam | None

    memory_limit: str | None

    memory_request: str | None

    min_insync_replicas: int | None

    replication_factor: int | None

    schema_registry_enabled: bool | None

    size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None

    storage_size_gb: int | None

    tiered_storage: bool | None

    volume_backend: str | None
    """Volume backend (a `VolumeBackend` id, from `GET
    /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the
    platform chooses the default. `403` when the backend is not granted to the environment,
    `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""
