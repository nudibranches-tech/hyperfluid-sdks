# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .organization_egress_entry_dto import (
        OrganizationEgressEntryDto,
        OrganizationEgressEntryDtoParam,
    )


@dataclasses.dataclass(kw_only=True)
class SetOrganizationEgressRequest(BaseModel):
    """The `SetOrganizationEgressRequest` object."""

    follows_platform: bool

    entries: (
        t.Sequence[OrganizationEgressEntryDto | OrganizationEgressEntryDtoParam]
        | None
        | Unset
    ) = UNSET

    resource_version: str | None | Unset = UNSET
    """The version the organization's list was read at. When given and the
    list changed since, nothing is written: 409 `concurrent_write`."""


class _SetOrganizationEgressRequestParamRequired(t.TypedDict):
    follows_platform: bool


class SetOrganizationEgressRequestParam(
    _SetOrganizationEgressRequestParamRequired, total=False
):
    """The JSON of :class:`SetOrganizationEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    entries: (
        t.Sequence[OrganizationEgressEntryDto | OrganizationEgressEntryDtoParam] | None
    )

    resource_version: str | None
    """The version the organization's list was read at. When given and the
    list changed since, nothing is written: 409 `concurrent_write`."""
