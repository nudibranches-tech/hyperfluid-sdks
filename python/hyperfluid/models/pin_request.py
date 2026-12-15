# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PinRequest(BaseModel):
    """The `PinRequest` object."""

    release_id: UUID

    reason: str | None | Unset = UNSET
    """Why, in the person's words: asked on a Return, kept in the pin ledger."""

    reviewed_hash: str | None | Unset = UNSET
    """Production only: the `content_hash` of the release the reviewer read."""


class _PinRequestParamRequired(t.TypedDict):
    release_id: UUID


class PinRequestParam(_PinRequestParamRequired, total=False):
    """The JSON of :class:`PinRequest` as a dict, keyed by its JSON names: methods take either."""

    reason: str | None
    """Why, in the person's words: asked on a Return, kept in the pin ledger."""

    reviewed_hash: str | None
    """Production only: the `content_hash` of the release the reviewer read."""
