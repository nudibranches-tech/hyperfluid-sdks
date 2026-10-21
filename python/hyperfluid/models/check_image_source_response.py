# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CheckImageSourceResponse(BaseModel):
    """The `CheckImageSourceResponse` object."""

    requested_at: str
    """The `hyperfluid.nudibranches.tech/check-requested-at` annotation
    written on the ContainerApp."""
