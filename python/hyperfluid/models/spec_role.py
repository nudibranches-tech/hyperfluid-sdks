# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SpecRole(BaseModel):
    """A kind of person who uses the product (`u<n>`, shown U-n), and what they come to do."""

    id: str

    name: str

    comes_to: list[str] | None = None
    """One to five short phrases."""

    devices: list[str] | None = None
    """`desktop`, `tablet`, `phone`. When none is written, the Screen has desktop and tablet; that
    default is never written into the file."""

    group: str | None = None
    """The directory group its people are in: informative until the template has sign-in."""


class _SpecRoleParamRequired(t.TypedDict):
    id: str

    name: str


class SpecRoleParam(_SpecRoleParamRequired, total=False):
    """The JSON of :class:`SpecRole` as a dict, keyed by its JSON names: methods take either."""

    comes_to: list[str]
    """One to five short phrases."""

    devices: list[str]
    """`desktop`, `tablet`, `phone`. When none is written, the Screen has desktop and tablet; that
    default is never written into the file."""

    group: str | None
    """The directory group its people are in: informative until the template has sign-in."""
