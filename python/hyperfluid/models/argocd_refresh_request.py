# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdRefreshRequest(BaseModel):
    """Asks Argo CD to compare the application with Git."""

    hard: bool | None = None
    """Drop Argo CD's caches for the application first."""


class ArgocdRefreshRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ArgocdRefreshRequest` as a dict, keyed by its JSON names: methods take either."""

    hard: bool
    """Drop Argo CD's caches for the application first."""
