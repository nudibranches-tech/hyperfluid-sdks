# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdProjectWarningClusterResourcesAllowedVariant(BaseModel):
    """The `ArgocdProjectWarningClusterResourcesAllowedVariant` object."""

    kind: t.Literal["cluster_resources_allowed"] = "cluster_resources_allowed"
