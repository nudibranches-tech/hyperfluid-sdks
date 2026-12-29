# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .harbor_egress_entry_dto import HarborEgressEntryDto, HarborEgressEntryDtoParam


@dataclasses.dataclass(kw_only=True)
class SetHarborEgressRequest(BaseModel):
    """The `SetHarborEgressRequest` object."""

    follows_organization: bool

    entries: (
        t.Sequence[HarborEgressEntryDto | HarborEgressEntryDtoParam] | None | Unset
    ) = UNSET

    resource_version: str | None | Unset = UNSET
    """The version the environment's list was read at. When given and the
    list changed since, nothing is written: 409 `concurrent_write`."""


class _SetHarborEgressRequestParamRequired(t.TypedDict):
    follows_organization: bool


class SetHarborEgressRequestParam(_SetHarborEgressRequestParamRequired, total=False):
    """The JSON of :class:`SetHarborEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    entries: t.Sequence[HarborEgressEntryDto | HarborEgressEntryDtoParam] | None

    resource_version: str | None
    """The version the environment's list was read at. When given and the
    list changed since, nothing is written: 409 `concurrent_write`."""
