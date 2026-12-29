# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_mode_dto import EgressModeDto


@dataclasses.dataclass(kw_only=True)
class EgressModeResponse(BaseModel):
    """The `EgressModeResponse` object."""

    tenant_mode: EgressModeDto
