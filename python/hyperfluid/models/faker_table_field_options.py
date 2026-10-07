# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class FakerTableFieldOptions(BaseModel):
    """The `FakerTableFieldOptions` object."""

    blank: float | None | Unset = UNSET
