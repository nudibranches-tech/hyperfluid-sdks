# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AcceptEgressOfferRequest(BaseModel):
    """The `AcceptEgressOfferRequest` object."""

    comment: str | None | Unset = UNSET

    expires_at: str | None | Unset = UNSET
    """RFC 3339, in the future."""


class AcceptEgressOfferRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`AcceptEgressOfferRequest` as a dict, keyed by its JSON names: methods take either."""

    comment: str | None

    expires_at: str | None
    """RFC 3339, in the future."""
