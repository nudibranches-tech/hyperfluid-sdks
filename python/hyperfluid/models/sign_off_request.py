# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignOffRequest(BaseModel):
    """`POST releases/{release_id}/sign-off`: the failing Examples the sign-off accepts; every one that
    fails on Staging must be listed (409 `failing_not_accepted`). Every Example no Staging check ran
    must be listed in `accepted_unchecked` (409 `unchecked_examples`, followed by their ids)."""

    accept_failing: list[str] | None = None

    accepted_unchecked: list[str] | None = None


class SignOffRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SignOffRequest` as a dict, keyed by its JSON names: methods take either."""

    accept_failing: list[str]

    accepted_unchecked: list[str]
