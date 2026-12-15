# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DesignSystemFact(BaseModel):
    """The design system `yggdrasil.yaml` names, and the newer version the platform offers."""

    id: str

    name: str

    version: str

    available: str | None = None
