# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateProductRequest(BaseModel):
    """The `UpdateProductRequest` object."""

    clear_steward: bool | None = None

    name: str | None | Unset = UNSET

    owner_group_id: UUID | None | Unset = UNSET

    production_harbor_id: UUID | None | Unset = UNSET
    """Production's harbor, under the same rule."""

    staging_harbor_id: UUID | None | Unset = UNSET
    """Preview's harbor: only the catalog's own, the one every environment is in. Any other is
    refused with 409 `harbor_not_in_catalog` (ADR-0060 D12)."""

    steward_group_id: UUID | None | Unset = UNSET


class UpdateProductRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateProductRequest` as a dict, keyed by its JSON names: methods take either."""

    clear_steward: bool

    name: str | None

    owner_group_id: UUID | None

    production_harbor_id: UUID | None
    """Production's harbor, under the same rule."""

    staging_harbor_id: UUID | None
    """Preview's harbor: only the catalog's own, the one every environment is in. Any other is
    refused with 409 `harbor_not_in_catalog` (ADR-0060 D12)."""

    steward_group_id: UUID | None
