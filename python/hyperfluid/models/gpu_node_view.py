# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .gpu_consumer_view import GpuConsumerView


@dataclasses.dataclass(kw_only=True)
class GpuNodeView(BaseModel):
    """One GPU node's inventory + allocation, projected from `GpuNode.status`."""

    allocatable: int
    """Allocatable GPUs (`Node.status.allocatable[key]`)."""

    allocated: int
    """GPUs claimed by scheduled workloads on this node."""

    capacity: int
    """Total GPUs on the node (`Node.status.capacity[key]`)."""

    consumers: list[GpuConsumerView]
    """Workloads consuming GPUs on this node, tenancy-redacted (see
    [`GpuConsumerView`])."""

    free: int
    """Free GPUs (`allocatable − allocated`)."""

    gpu_resource_key: str
    """GPU extended-resource key, e.g. "amd.com/gpu"."""

    node_name: str
    """Node name (== `GpuNode` CR name)."""

    schedulable: bool
    """Node Ready & not cordoned / NoSchedule-tainted."""

    taints: list[str]
    """Node taints, e.g. ["chimera-hdi=true:NoSchedule"]."""

    last_observed: str | None = None
    """When the operator last observed this node (RFC3339)."""

    product_name: str | None = None
    """GPU product model (from the `*.product-name` label)."""

    vendor: str | None = None
    """Vendor: "amd" | "nvidia"."""

    vram_per_device: str | None = None
    """Per-device VRAM (from the `*.vram` label)."""
