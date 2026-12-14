# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrganizationsSpec(BaseModel):
    """The `OrganizationsSpec` object."""

    enabled: bool

    roles: list[str] | None = None
    """Roles a member can hold in an organization."""


class _OrganizationsSpecParamRequired(t.TypedDict):
    enabled: bool


class OrganizationsSpecParam(_OrganizationsSpecParamRequired, total=False):
    """The JSON of :class:`OrganizationsSpec` as a dict, keyed by its JSON names: methods take either."""

    roles: list[str]
    """Roles a member can hold in an organization."""
