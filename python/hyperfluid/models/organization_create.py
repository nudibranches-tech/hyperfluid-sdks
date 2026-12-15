# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrganizationCreate(BaseModel):
    """The `OrganizationCreate` object."""

    name: str

    slug: str

    domains: list[str] | None = None


class _OrganizationCreateParamRequired(t.TypedDict):
    name: str

    slug: str


class OrganizationCreateParam(_OrganizationCreateParamRequired, total=False):
    """The JSON of :class:`OrganizationCreate` as a dict, keyed by its JSON names: methods take either."""

    domains: list[str]
