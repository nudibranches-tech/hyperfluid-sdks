# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressManagerDto(BaseModel):
    """The `EgressManagerDto` object."""

    display_name: str

    kind: str
    """`user` | `group` | `service_account`."""
