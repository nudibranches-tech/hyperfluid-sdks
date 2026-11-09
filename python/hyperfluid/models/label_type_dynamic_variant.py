# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dynamic_label_placeholder import (
        DynamicLabelPlaceholder,
        DynamicLabelPlaceholderParam,
    )


@dataclasses.dataclass(kw_only=True)
class LabelTypeDynamicVariant(BaseModel):
    """Dynamic label - category path with extracted placeholders"""

    format: str
    """Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")"""

    placeholders: list[DynamicLabelPlaceholder]
    """Placeholders to extract from the document"""

    type: t.Literal["dynamic"] = "dynamic"


class LabelTypeDynamicVariantParam(t.TypedDict):
    """The JSON of :class:`LabelTypeDynamicVariant` as a dict, keyed by its JSON names: methods take either."""

    format: str
    """Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")"""

    placeholders: t.Sequence[DynamicLabelPlaceholder | DynamicLabelPlaceholderParam]
    """Placeholders to extract from the document"""

    type: t.Literal["dynamic"]
