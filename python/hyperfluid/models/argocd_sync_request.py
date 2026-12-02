# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdSyncRequest(BaseModel):
    """The `ArgocdSyncRequest` object."""

    prune: bool | None = None
    """Delete the resources Git no longer has."""


class ArgocdSyncRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ArgocdSyncRequest` as a dict, keyed by its JSON names: methods take either."""

    prune: bool
    """Delete the resources Git no longer has."""
