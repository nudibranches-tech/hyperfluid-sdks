# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_hf_deployment_response import FlinkHfDeploymentResponse


@dataclasses.dataclass(kw_only=True)
class FlinkHfDeploymentsPage(BaseModel):
    """One page of deployments and the total matching the same filters."""

    data: list[FlinkHfDeploymentResponse]

    limit: int

    page: int

    total: int
