# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_object_ref import HelmConversionObjectRef


@dataclasses.dataclass(kw_only=True)
class HelmConversionLedgerSecret(BaseModel):
    """The `HelmConversionLedgerSecret` object."""

    keys: list[str]

    name: str

    used_by: list[HelmConversionObjectRef]
