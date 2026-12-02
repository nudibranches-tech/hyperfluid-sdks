# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .manifest_result import ManifestResult


@dataclasses.dataclass(kw_only=True)
class ApplyManifestsResponse(BaseModel):
    """The `ApplyManifestsResponse` object."""

    results: list[ManifestResult]
