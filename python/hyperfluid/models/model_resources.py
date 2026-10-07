# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelResources(BaseModel):
    """Resource requests for the model serving instance."""

    cpu: str | None = None
    """CPU request (e.g. "2", "4")"""

    gpu: int | None = None
    """Number of GPUs (0 for CPU-only)"""

    memory: str | None = None
    """Memory request (e.g. "8Gi", "16Gi")"""
