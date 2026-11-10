# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchHfBucketRequest(BaseModel):
    """The `PatchHFBucketRequest` object."""

    freeze_writes: bool | None | Unset = UNSET
    """Toggle write freeze. Reads stay unaffected."""

    quota_gb: int | None | Unset = UNSET
    """New per-bucket quota in GB. `Some(0)` clears the quota (admins only)."""

    sensitivity: str | None | Unset = UNSET
    """Raise or lower the data classification (ADR-0048 D3, decision 13).
    Raising to `High` is refused when the bucket's zone resolves to a
    backend whose perimeter is `Outside` the customer's certified
    perimeter."""


class PatchHfBucketRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchHfBucketRequest` as a dict, keyed by its JSON names: methods take either."""

    freeze_writes: bool | None
    """Toggle write freeze. Reads stay unaffected."""

    quota_gb: int | None
    """New per-bucket quota in GB. `Some(0)` clears the quota (admins only)."""

    sensitivity: str | None
    """Raise or lower the data classification (ADR-0048 D3, decision 13).
    Raising to `High` is refused when the bucket's zone resolves to a
    backend whose perimeter is `Outside` the customer's certified
    perimeter."""
