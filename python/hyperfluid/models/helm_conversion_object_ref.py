# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionObjectRef(BaseModel):
    """The `HelmConversionObjectRef` object."""

    kind: str

    name: str
