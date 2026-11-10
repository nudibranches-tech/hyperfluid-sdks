# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision_surface import DecisionSurface
    from .model_config import ModelConfig
    from .model_resources import ModelResources
    from .model_runtime import ModelRuntime
    from .model_serving_phase import ModelServingPhase
    from .model_type import ModelType


@dataclasses.dataclass(kw_only=True)
class ModelServingResponse(BaseModel):
    """The `ModelServingResponse` object."""

    config: ModelConfig

    display_name: str
    """Human-readable display name"""

    enabled: bool
    """`false` when the workload has been stopped (#3712) — still listed,
    still deletable, holding no GPU."""

    model_id: str
    """Model identifier"""

    model_type: ModelType

    name: str
    """CRD resource name"""

    ready_replicas: int
    """Ready replicas"""

    resources: ModelResources

    runtime: ModelRuntime

    total_replicas: int
    """Total desired replicas"""

    decision_surfaces: list[DecisionSurface] | None = None
    """The decision surfaces this serving exposes, as published by the
    operator (decision servings only; `None` otherwise)."""

    endpoint: str | None = None
    """OpenAI-compatible endpoint"""

    message: str | None = None
    """The human sentence behind [`Self::phase`]. For an unschedulable pod
    this is the SCHEDULER's own message, carried verbatim so the console
    can show it without kubectl (#3711)."""

    phase: ModelServingPhase | None = None

    reason: str | None = None
    """Machine-readable reason behind [`Self::phase`] — `Unschedulable`,
    `GpuBudgetExceeded`, `NotEntitled`… `None` while nothing is wrong."""
