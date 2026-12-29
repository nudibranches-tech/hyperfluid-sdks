# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .resource_requirements_spec import (
        ResourceRequirementsSpec,
        ResourceRequirementsSpecParam,
    )
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class PatchHfKeyValueCacheCrdRequestBody(BaseModel):
    """The `PatchHfKeyValueCacheCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    image: str | None | Unset = UNSET
    """Valkey container image."""

    maxmemory: str | None | Unset = UNSET
    """Valkey maxmemory setting."""

    maxmemory_policy: str | None | Unset = UNSET
    """Valkey eviction policy."""

    port_forward: bool | None | Unset = UNSET
    """Port forwarding. `v` sets `spec.portForward` to `v`
    (`false` is written, not dropped); absent leaves it as it is. `true` is
    refused with 403 `PORT_FORWARD_DISABLED` while the platform
    administrator keeps the `key_value_caches_port_forward` rule off."""

    resources: (
        ResourceRequirementsSpec | ResourceRequirementsSpecParam | None | Unset
    ) = UNSET

    tags: list[str] | None | Unset = UNSET
    """User-defined tags."""


class PatchHfKeyValueCacheCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchHfKeyValueCacheCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    image: str | None
    """Valkey container image."""

    maxmemory: str | None
    """Valkey maxmemory setting."""

    maxmemory_policy: str | None
    """Valkey eviction policy."""

    port_forward: bool | None
    """Port forwarding. `v` sets `spec.portForward` to `v`
    (`false` is written, not dropped); absent leaves it as it is. `true` is
    refused with 403 `PORT_FORWARD_DISABLED` while the platform
    administrator keeps the `key_value_caches_port_forward` rule off."""

    resources: ResourceRequirementsSpec | ResourceRequirementsSpecParam | None

    tags: list[str] | None
    """User-defined tags."""
