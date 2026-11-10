# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchHarborStorageBindingRequest(BaseModel):
    """The `PatchHarborStorageBindingRequest` object."""

    quota_gb: int | None | Unset = UNSET
    """New per-tenant storage quota in GB. Enforced by RGW on the tenant
    owner. Omit to leave the quota unchanged."""


class PatchHarborStorageBindingRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchHarborStorageBindingRequest` as a dict, keyed by its JSON names: methods take either."""

    quota_gb: int | None
    """New per-tenant storage quota in GB. Enforced by RGW on the tenant
    owner. Omit to leave the quota unchanged."""
