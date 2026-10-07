# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DevWorkstationNetworkResponse(BaseModel):
    """Wire shape of `DevWorkstation.spec.network`."""

    allowlists: list[str]

    egress_profile: str

    extra_fqdns: list[str]

    llm_providers: list[str]
