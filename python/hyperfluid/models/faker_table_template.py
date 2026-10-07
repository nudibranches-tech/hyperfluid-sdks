# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .template_faker_field import TemplateFakerField


@dataclasses.dataclass(kw_only=True)
class FakerTableTemplate(BaseModel):
    """The `FakerTableTemplate` object."""

    fields: list[TemplateFakerField]

    name: str
