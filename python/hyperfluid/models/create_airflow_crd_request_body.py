# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .airflow_egress_request import AirflowEgressRequest, AirflowEgressRequestParam
    from .airflow_node_tier import AirflowNodeTier, AirflowNodeTierLiteral


@dataclasses.dataclass(kw_only=True)
class CreateAirflowCrdRequestBody(BaseModel):
    """The `CreateAirflowCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    config: dict[str, str] | None | Unset = UNSET
    """`airflow.cfg` overrides as `section.key` → value (rendered as
    `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth,
    execution API, database, remote logging, secrets backend — are refused
    with a 400 listing them."""

    dag_bucket_ref: str | None | Unset = UNSET
    """Name of an existing bucket (in the Harbor namespace) to use for DAG
    delivery. When omitted, the operator provisions a dedicated HFBucket
    `{name}-airflow` (ADR-0021 §1)."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    egress: AirflowEgressRequest | AirflowEgressRequestParam | None | Unset = UNSET

    node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None = None

    postgres_ref: str | None | Unset = UNSET
    """Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
    Airflow's metadata DB. When omitted, the operator provisions a dedicated
    `ManagedPostgreSQL`."""

    runtime_image: str | None | Unset = UNSET
    """Override the platform Airflow runtime image. When omitted, the
    operator-default image is used."""

    sleep_mode: bool | None = None
    """Sleep mode: scale all components to 0 (schedules stop firing)."""

    tags: list[str] | None = None
    """User-defined tags (DB-only, not stored in the CRD)."""

    task_quota_max_pods: int | None | Unset = UNSET
    """`count/pods` ceiling for the environment's task namespace. Omitted or
    `0` leaves the platform default in charge (nothing is persisted)."""

    triggerer_enabled: bool | None = None
    """Deferrable-operator (triggerer) support. Defaults to enabled
    (ADR-0019 §2)."""


class _CreateAirflowCrdRequestBodyParamRequired(t.TypedDict):
    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""


class CreateAirflowCrdRequestBodyParam(
    _CreateAirflowCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateAirflowCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, str] | None
    """`airflow.cfg` overrides as `section.key` → value (rendered as
    `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth,
    execution API, database, remote logging, secrets backend — are refused
    with a 400 listing them."""

    dag_bucket_ref: str | None
    """Name of an existing bucket (in the Harbor namespace) to use for DAG
    delivery. When omitted, the operator provisions a dedicated HFBucket
    `{name}-airflow` (ADR-0021 §1)."""

    description: str | None
    """Optional description (DB-only, not stored in the CRD)."""

    egress: AirflowEgressRequest | AirflowEgressRequestParam | None

    node_tier: AirflowNodeTier | AirflowNodeTierLiteral

    postgres_ref: str | None
    """Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
    Airflow's metadata DB. When omitted, the operator provisions a dedicated
    `ManagedPostgreSQL`."""

    runtime_image: str | None
    """Override the platform Airflow runtime image. When omitted, the
    operator-default image is used."""

    sleep_mode: bool
    """Sleep mode: scale all components to 0 (schedules stop firing)."""

    tags: list[str]
    """User-defined tags (DB-only, not stored in the CRD)."""

    task_quota_max_pods: int | None
    """`count/pods` ceiling for the environment's task namespace. Omitted or
    `0` leaves the platform default in charge (nothing is persisted)."""

    triggerer_enabled: bool
    """Deferrable-operator (triggerer) support. Defaults to enabled
    (ADR-0019 §2)."""
