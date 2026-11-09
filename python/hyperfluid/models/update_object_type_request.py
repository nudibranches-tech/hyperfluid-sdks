# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateObjectTypeRequest(BaseModel):
    """`api_name` is deliberately absent — see [`ObjectType::api_name`].

    PATCH semantics are COALESCE-based: a field that is absent (or `null`) in
    the request body is left unchanged, and a nullable column can therefore
    NOT be cleared back to `NULL` via PATCH — grounding
    (`data_dock_id`/`backing_*`/`primary_key_column`) is effectively one-way
    for now (ungrounding would be delete+recreate)."""

    backing_catalog: str | None | Unset = UNSET

    backing_schema: str | None | Unset = UNSET

    backing_table: str | None | Unset = UNSET

    color: str | None | Unset = UNSET

    data_dock_id: UUID | None | Unset = UNSET

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    icon: str | None | Unset = UNSET

    plural_display_name: str | None | Unset = UNSET

    primary_key_column: str | None | Unset = UNSET


class UpdateObjectTypeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateObjectTypeRequest` as a dict, keyed by its JSON names: methods take either."""

    backing_catalog: str | None

    backing_schema: str | None

    backing_table: str | None

    color: str | None

    data_dock_id: UUID | None

    description: str | None

    display_name: str | None

    icon: str | None

    plural_display_name: str | None

    primary_key_column: str | None
