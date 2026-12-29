# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateObjectTypeRequest(BaseModel):
    """Update of an object type. `api_name` cannot change."""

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
