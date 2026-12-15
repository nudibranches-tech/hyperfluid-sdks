# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .model_check import ModelCheck
    from .readiness_item import ReadinessItem


@dataclasses.dataclass(kw_only=True)
class SetupReadiness(BaseModel):
    """What `GET …/yggdrasil/readiness` returns: what the environment still needs, empty when an app
    can go from a need to a running build."""

    items: list[ReadinessItem]

    ready: bool
    """Nothing blocks: Start is offered."""

    model: ModelCheck | None = None
