# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .hf_data_type import HfDataType


@dataclasses.dataclass(kw_only=True)
class HfCollumn(BaseModel):
    """The `HfCollumn` object."""

    data_type: HfDataType

    name: str
