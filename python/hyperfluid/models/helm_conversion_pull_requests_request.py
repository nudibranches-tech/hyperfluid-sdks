# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionPullRequestsRequest(BaseModel):
    """`PUT /repositories/{repository_id}/pull-requests`."""

    allow: bool


class HelmConversionPullRequestsRequestParam(t.TypedDict):
    """The JSON of :class:`HelmConversionPullRequestsRequest` as a dict, keyed by its JSON names: methods take either."""

    allow: bool
