# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_validation_error import HelmConversionValidationError


@dataclasses.dataclass(kw_only=True)
class HelmConversionValidationErrors(BaseModel):
    """The `HelmConversionValidationErrors` object."""

    errors: list[HelmConversionValidationError]

    total: int
