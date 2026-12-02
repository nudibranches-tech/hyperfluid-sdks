# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdLastSync(BaseModel):
    """The `ArgocdLastSync` object."""

    at: datetime

    automated: bool

    revision: str | None = None
