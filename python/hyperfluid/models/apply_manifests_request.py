# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApplyManifestsRequest(BaseModel):
    """The `ApplyManifestsRequest` object."""

    documents: str
    """Multi-document YAML, 1 MiB at most."""


class ApplyManifestsRequestParam(t.TypedDict):
    """The JSON of :class:`ApplyManifestsRequest` as a dict, keyed by its JSON names: methods take either."""

    documents: str
    """Multi-document YAML, 1 MiB at most."""
