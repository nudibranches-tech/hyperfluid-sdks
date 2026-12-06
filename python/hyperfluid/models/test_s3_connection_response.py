# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TestS3ConnectionResponse(BaseModel):
    """`success` is false when the probe ran and failed; `message` names the step
    that failed (`endpoint`, `secret`, `bucket`, `list`) and never the key."""

    message: str

    success: bool
