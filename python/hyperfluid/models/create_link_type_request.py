# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateLinkTypeRequest(BaseModel):
    """The `CreateLinkTypeRequest` object."""

    api_name: str

    cardinality: str

    display_name: str

    source_object_type_id: UUID

    target_object_type_id: UUID

    description: str | None | Unset = UNSET

    source_property: str | None | Unset = UNSET

    target_property: str | None | Unset = UNSET


class _CreateLinkTypeRequestParamRequired(t.TypedDict):
    api_name: str

    cardinality: str

    display_name: str

    source_object_type_id: UUID

    target_object_type_id: UUID


class CreateLinkTypeRequestParam(_CreateLinkTypeRequestParamRequired, total=False):
    """The JSON of :class:`CreateLinkTypeRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    source_property: str | None

    target_property: str | None
