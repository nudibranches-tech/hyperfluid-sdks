# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeChange(BaseModel):
    """The `CodeChange` object."""

    file_name: str

    fixed_code: str
