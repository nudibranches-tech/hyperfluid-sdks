# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .container_row import ContainerRow
    from .declared_network import DeclaredNetwork
    from .image_scan_detail import ImageScanDetail
    from .observed_flows import ObservedFlows
    from .workload_row import WorkloadRow


@dataclasses.dataclass(kw_only=True)
class WorkloadDetail(BaseModel):
    """The `WorkloadDetail` object."""

    containers: list[ContainerRow]

    images: list[ImageScanDetail]

    network: DeclaredNetwork

    observed: ObservedFlows

    workload: WorkloadRow
