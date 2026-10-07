# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class FileSorterRoutingConfig(BaseModel):
    """FileSorter routing configuration"""

    default_category: str | None | Unset = UNSET
    """Default category if no label matches"""

    source_prefix_regex: str | None | Unset = UNSET
    """Regex to extract prefix from source path (single capture group)"""
