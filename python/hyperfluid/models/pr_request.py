# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PrRequest(BaseModel):
    """The `PrRequest` object."""

    title: str

    allow_origin_mismatch: bool | None | Unset = UNSET
    """Push even though the clone's `origin` is not the repository registered
    for this directory (a reused folder, or a deliberate repoint such as a
    fork). Without it such a push answers 409 `origin_mismatch`, with the real
    origin in `fields[1]`; resend with `true` only after the user confirmed
    that origin. Local commits never need it."""

    body: str | None = None


class _PrRequestParamRequired(t.TypedDict):
    title: str


class PrRequestParam(_PrRequestParamRequired, total=False):
    """The JSON of :class:`PrRequest` as a dict, keyed by its JSON names: methods take either."""

    allow_origin_mismatch: bool | None
    """Push even though the clone's `origin` is not the repository registered
    for this directory (a reused folder, or a deliberate repoint such as a
    fork). Without it such a push answers 409 `origin_mismatch`, with the real
    origin in `fields[1]`; resend with `true` only after the user confirmed
    that origin. Local commits never need it."""

    body: str
