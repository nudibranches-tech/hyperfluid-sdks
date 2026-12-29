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
class UpdateKafkaHfServiceRequest(BaseModel):
    """A field left out is left alone; a JSON `null` on a resource field clears its override."""

    authorization: (
        KafkaAuthorizationModeDto | KafkaAuthorizationModeDtoLiteral | None | Unset
    ) = UNSET

    broker_replicas: int | None | Unset = UNSET

    consumer_lag_metrics: bool | None | Unset = UNSET

    cpu_limit: str | None | Unset = UNSET

    cpu_request: str | None | Unset = UNSET

    cruise_control: bool | None | Unset = UNSET

    description: str | None | Unset = UNSET

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    external_access: (
        KafkaExternalAccessDto | KafkaExternalAccessDtoParam | None | Unset
    ) = UNSET

    force: bool | None | Unset = UNSET
    """Switches to `grants` although principals other than the cluster's own service accounts
    used it in the last 7 days (they lose access). Not stored."""

    memory_limit: str | None | Unset = UNSET

    memory_request: str | None | Unset = UNSET

    min_insync_replicas: int | None | Unset = UNSET

    replication_factor: int | None | Unset = UNSET

    schema_registry_enabled: bool | None | Unset = UNSET

    size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None | Unset = UNSET

    sleep_mode: bool | None | Unset = UNSET
    """`true` puts the cluster to sleep (409 `KAFKA_SLEEP_BLOCKED_BY_CDC` while a running
    postgres-cdc connector uses it, 409 `KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS` during a
    node pool migration); `false` wakes it."""

    storage_size_gb: int | None | Unset = UNSET

    tiered_storage: bool | None | Unset = UNSET


class UpdateKafkaHfServiceRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateKafkaHfServiceRequest` as a dict, keyed by its JSON names: methods take either."""

    authorization: KafkaAuthorizationModeDto | KafkaAuthorizationModeDtoLiteral | None

    broker_replicas: int | None

    consumer_lag_metrics: bool | None

    cpu_limit: str | None

    cpu_request: str | None

    cruise_control: bool | None

    description: str | None

    egress: WorkloadEgress | WorkloadEgressParam | None

    external_access: KafkaExternalAccessDto | KafkaExternalAccessDtoParam | None

    force: bool | None
    """Switches to `grants` although principals other than the cluster's own service accounts
    used it in the last 7 days (they lose access). Not stored."""

    memory_limit: str | None

    memory_request: str | None

    min_insync_replicas: int | None

    replication_factor: int | None

    schema_registry_enabled: bool | None

    size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None

    sleep_mode: bool | None
    """`true` puts the cluster to sleep (409 `KAFKA_SLEEP_BLOCKED_BY_CDC` while a running
    postgres-cdc connector uses it, 409 `KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS` during a
    node pool migration); `false` wakes it."""

    storage_size_gb: int | None

    tiered_storage: bool | None
