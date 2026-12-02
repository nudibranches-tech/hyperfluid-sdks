# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdChangeRevisionRequest(BaseModel):
    """Points an application at another branch, tag or version."""

    revision: str
    """A plain name: at most 255 of `A-Za-z0-9._/+@-`, no `..`, `refs/` only
    as `refs/heads/` or `refs/tags/`."""


class ArgocdChangeRevisionRequestParam(t.TypedDict):
    """The JSON of :class:`ArgocdChangeRevisionRequest` as a dict, keyed by its JSON names: methods take either."""

    revision: str
    """A plain name: at most 255 of `A-Za-z0-9._/+@-`, no `..`, `refs/` only
    as `refs/heads/` or `refs/tags/`."""
