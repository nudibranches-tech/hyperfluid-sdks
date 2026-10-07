# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dynamic_label import DynamicLabel


@dataclasses.dataclass(kw_only=True)
class LabelTypeDynamicVariant(BaseModel):
    """Dynamic label - category path with extracted placeholders"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("dynamic_label",)

    dynamic_label: DynamicLabel

    type: t.Literal["dynamic"] = "dynamic"
