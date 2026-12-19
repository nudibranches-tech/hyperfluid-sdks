# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AskedPermission(BaseModel):
    """The `AskedPermission` object."""

    permission: str
    """The permission key a 403 named (`required_permission`)."""

    scope: str | None | Unset = UNSET
    """The scope path the 403 named (`resource`); absent or blank is
    organization-wide."""


class _AskedPermissionParamRequired(t.TypedDict):
    permission: str
    """The permission key a 403 named (`required_permission`)."""


class AskedPermissionParam(_AskedPermissionParamRequired, total=False):
    """The JSON of :class:`AskedPermission` as a dict, keyed by its JSON names: methods take either."""

    scope: str | None
    """The scope path the 403 named (`resource`); absent or blank is
    organization-wide."""
