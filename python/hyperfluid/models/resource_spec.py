# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResourceSpec(BaseModel):
    """CPU / memory quantity for a single resource axis (e.g. "500m", "256Mi")."""

    cpu: str | None = None
    """CPU quantity (e.g. "250m", "1")"""

    memory: str | None = None
    """Memory quantity (e.g. "128Mi", "1Gi")"""


class ResourceSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`ResourceSpec` as a dict, keyed by its JSON names: methods take either."""

    cpu: str | None
    """CPU quantity (e.g. "250m", "1")"""

    memory: str | None
    """Memory quantity (e.g. "128Mi", "1Gi")"""
