# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GpgPublicKey(BaseModel):
    """The `GpgPublicKey` object."""

    ascii_armor: str

    key_id: str
