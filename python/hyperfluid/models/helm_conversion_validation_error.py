# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionValidationError(BaseModel):
    """The `HelmConversionValidationError` object."""

    pointer: str

    rule: str
    """`HC001` to `HC012`."""

    code: str | None = None

    document: int | None = None
