# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_object_ref import HelmConversionObjectRef


@dataclasses.dataclass(kw_only=True)
class HelmConversionMaskedValue(BaseModel):
    """The `HelmConversionMaskedValue` object."""

    pointer: str

    source: HelmConversionObjectRef
