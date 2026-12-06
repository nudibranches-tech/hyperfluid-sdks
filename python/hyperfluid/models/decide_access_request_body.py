# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DecideAccessRequestBody(BaseModel):
    """The `DecideAccessRequestBody` object."""

    comment: str | None | Unset = UNSET
    """An optional note kept with the approval, at most 2000 characters."""

    impact_hash: str | None | Unset = UNSET
    """The `impact_hash` of the impact you read for this request
    (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    the request, or what approving it would do, is no longer what it was.
    Required for a request for access; a request of another kind has no
    impact and ignores it."""


class DecideAccessRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`DecideAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    comment: str | None
    """An optional note kept with the approval, at most 2000 characters."""

    impact_hash: str | None
    """The `impact_hash` of the impact you read for this request
    (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    the request, or what approving it would do, is no longer what it was.
    Required for a request for access; a request of another kind has no
    impact and ignores it."""
