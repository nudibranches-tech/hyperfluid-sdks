# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileSorterRoutingConfig(BaseModel):
    """FileSorter routing configuration"""

    default_category: str | None = None
    """Default category if no label matches"""

    source_prefix_regex: str | None = None
    """Regex to extract prefix from source path (single capture group)"""


class FileSorterRoutingConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`FileSorterRoutingConfig` as a dict, keyed by its JSON names: methods take either."""

    default_category: str | None
    """Default category if no label matches"""

    source_prefix_regex: str | None
    """Regex to extract prefix from source path (single capture group)"""
