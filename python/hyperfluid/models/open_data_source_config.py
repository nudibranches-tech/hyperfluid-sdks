# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OpenDataSourceConfig(BaseModel):
    """Open Data connector source configuration"""

    dataset_id: str
    """Dataset identifier from the open data catalog (e.g., "rnic")"""


class OpenDataSourceConfigParam(t.TypedDict):
    """The JSON of :class:`OpenDataSourceConfig` as a dict, keyed by its JSON names: methods take either."""

    dataset_id: str
    """Dataset identifier from the open data catalog (e.g., "rnic")"""
