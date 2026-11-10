# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DiscardRequest(BaseModel):
    """The `DiscardRequest` object."""

    path: str
    """Repo-relative path to revert (`git checkout -- <path>`)."""


class DiscardRequestParam(t.TypedDict):
    """The JSON of :class:`DiscardRequest` as a dict, keyed by its JSON names: methods take either."""

    path: str
    """Repo-relative path to revert (`git checkout -- <path>`)."""
