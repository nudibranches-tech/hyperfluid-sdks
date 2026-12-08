# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RestartVirtualMachineResponse(BaseModel):
    """The `RestartVirtualMachineResponse` object."""

    restart_request: str
    """The token written to `spec.restartRequest`. The restart is handled
    once the operator stamps it on the virtual machine it runs."""
