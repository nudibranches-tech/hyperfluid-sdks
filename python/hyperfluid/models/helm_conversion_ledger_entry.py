# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_object_ref import HelmConversionObjectRef


@dataclasses.dataclass(kw_only=True)
class HelmConversionLedgerEntry(BaseModel):
    """The `HelmConversionLedgerEntry` object."""

    note: str

    outcome: str
    """`converted`, `approximated` or `not_converted`."""

    source_kind: str

    source_name: str

    targets: list[HelmConversionObjectRef]

    template: str
