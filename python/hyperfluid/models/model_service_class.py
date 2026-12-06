# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .class_source import ClassSource
    from .model_owner import ModelOwner


@dataclasses.dataclass(kw_only=True)
class ModelServiceClass(BaseModel):
    """The service class the organization gets on one model (D8)."""

    class_applies: bool
    """The model's policy has a `priority` block, so classes are in force on
    it. False: the gateway applies no class and serves in arrival order."""

    model: str

    owner: ModelOwner

    service_class: str

    source: ClassSource

    reserved_slots: int | None = None
    """Reserved slots listed for the organization on this model, cluster-wide."""
