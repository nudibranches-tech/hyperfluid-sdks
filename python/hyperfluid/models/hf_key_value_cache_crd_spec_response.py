# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_requirements_spec import ResourceRequirementsSpec
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class HfKeyValueCacheCrdSpecResponse(BaseModel):
    """The `HfKeyValueCacheCrdSpecResponse` object."""

    image: str

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    maxmemory: str | None = None

    maxmemory_policy: str | None = None

    port_forward: bool | None = None
    """Whether port forwarding (`spec.portForward`) is on for this cache: principals holding
    `hf_key_value_cache:port_forward` on it can open a tunnel to its port. Tunnels open only
    while the platform's rules allow them too (`port_forward_allowed`). Absent reads as off."""

    port_forward_allowed: bool | None = None
    """Whether the platform allows port forwarding for this cache's
    organization: the effective `key_value_caches_port_forward` security
    rule, which folds in the platform-wide `port_forward` rule and the
    availability. Off means a platform administrator must allow it before
    the owner's flag (`port_forward`) can take effect. Read-only, never
    accepted as input."""

    resources: ResourceRequirementsSpec | None = None
