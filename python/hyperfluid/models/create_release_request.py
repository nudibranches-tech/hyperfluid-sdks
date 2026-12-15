# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateReleaseRequest(BaseModel):
    """`POST products/{product_id}/releases`: a release of `main` up to `commit_sha` (default: the
    head of `main`)."""

    commit_sha: str | None | Unset = UNSET


class CreateReleaseRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`CreateReleaseRequest` as a dict, keyed by its JSON names: methods take either."""

    commit_sha: str | None
