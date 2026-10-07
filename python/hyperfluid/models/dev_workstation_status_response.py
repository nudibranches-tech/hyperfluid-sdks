# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DevWorkstationStatusResponse(BaseModel):
    """The `DevWorkstationStatusResponse` object."""

    phase: str

    message: str | None = None

    pod_name: str | None = None

    pod_namespace: str | None = None

    template_ref: str | None = None
    """`WorkstationTemplate` name the workstation was created from. `None` =
    platform default base."""
