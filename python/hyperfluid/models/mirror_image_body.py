# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MirrorImageBody(BaseModel):
    """One image to keep warm in a proxy's cache."""

    reference: str
    """Tag or digest to pre-sync (`16`, `sha256:...`)."""

    repository: str
    """Repository path on the upstream (`library/postgres`)."""


class MirrorImageBodyParam(t.TypedDict):
    """The JSON of :class:`MirrorImageBody` as a dict, keyed by its JSON names: methods take either."""

    reference: str
    """Tag or digest to pre-sync (`16`, `sha256:...`)."""

    repository: str
    """Repository path on the upstream (`library/postgres`)."""
