# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_field_reference import PipelineFieldReference


@dataclasses.dataclass(kw_only=True)
class PipelineDetailField(BaseModel):
    """A single labeled field shown on a connector detail page.
    Sensitive fields are masked in the UI; copyable fields show a copy button."""

    copyable: bool

    label: str

    sensitive: bool

    value: str

    reference: PipelineFieldReference | None = None
