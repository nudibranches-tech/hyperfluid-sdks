# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CheckoutRequest(BaseModel):
    """The `CheckoutRequest` object."""

    branch: str
    """Branch to switch to (or create when `create` is true)."""

    create: bool | None = None
    """Create the branch from the current HEAD instead of switching to an
    existing one (`git checkout -b`)."""


class _CheckoutRequestParamRequired(t.TypedDict):
    branch: str
    """Branch to switch to (or create when `create` is true)."""


class CheckoutRequestParam(_CheckoutRequestParamRequired, total=False):
    """The JSON of :class:`CheckoutRequest` as a dict, keyed by its JSON names: methods take either."""

    create: bool
    """Create the branch from the current HEAD instead of switching to an
    existing one (`git checkout -b`)."""
