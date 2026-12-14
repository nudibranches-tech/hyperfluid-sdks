# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .airflow_egress_request import AirflowEgressRequest, AirflowEgressRequestParam
    from .airflow_node_tier import AirflowNodeTier, AirflowNodeTierLiteral


@dataclasses.dataclass(kw_only=True)
class PatchAirflowCrdRequestBody(BaseModel):
    """The `PatchAirflowCrdRequestBody` object."""

    config: dict[str, str] | None | Unset = UNSET
    """Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map
    clears them. Platform-owned keys are refused with a 400 listing them."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    egress: AirflowEgressRequest | AirflowEgressRequestParam | None | Unset = UNSET

    egress_generation: int | None | Unset = UNSET
    """The `generation` of the `GET .../crd` the egress form was filled from.
    With `egress`, the `PATCH` is refused with `409` (`fields:
    ["AIRFLOW_EGRESS_CHANGED"]`) when the environment's spec changed since,
    so a stale form never re-adds what someone else just removed. Ignored
    without `egress`; omitted = no check."""

    node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None | Unset = UNSET

    runtime_image: str | None | Unset = UNSET
    """Override the platform Airflow runtime image. Omitted = unchanged;
    `null` (or an empty string) clears the pin back to the platform default."""

    sleep_mode: bool | None | Unset = UNSET
    """Sleep mode: scale all components to 0."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in the CRD)."""

    task_quota_max_pods: int | None | Unset = UNSET
    """Replace the task namespace's `count/pods` ceiling. Omitted = unchanged;
    `0` clears it back to the platform default."""

    triggerer_enabled: bool | None | Unset = UNSET
    """Deferrable-operator (triggerer) support."""


class PatchAirflowCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchAirflowCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, str] | None
    """Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map
    clears them. Platform-owned keys are refused with a 400 listing them."""

    description: str | None
    """Optional description (DB-only, not stored in the CRD)."""

    egress: AirflowEgressRequest | AirflowEgressRequestParam | None

    egress_generation: int | None
    """The `generation` of the `GET .../crd` the egress form was filled from.
    With `egress`, the `PATCH` is refused with `409` (`fields:
    ["AIRFLOW_EGRESS_CHANGED"]`) when the environment's spec changed since,
    so a stale form never re-adds what someone else just removed. Ignored
    without `egress`; omitted = no check."""

    node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None

    runtime_image: str | None
    """Override the platform Airflow runtime image. Omitted = unchanged;
    `null` (or an empty string) clears the pin back to the platform default."""

    sleep_mode: bool | None
    """Sleep mode: scale all components to 0."""

    tags: list[str] | None
    """User-defined tags (DB-only, not stored in the CRD)."""

    task_quota_max_pods: int | None
    """Replace the task namespace's `count/pods` ceiling. Omitted = unchanged;
    `0` clears it back to the platform default."""

    triggerer_enabled: bool | None
    """Deferrable-operator (triggerer) support."""
