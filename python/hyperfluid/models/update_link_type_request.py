# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateLinkTypeRequest(BaseModel):
    """Update of a link type. Its two endpoints (`source_object_type_id`, `target_object_type_id`)
    cannot change: delete the link type and create another."""

    cardinality: str | None | Unset = UNSET

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    source_property: str | None | Unset = UNSET

    target_property: str | None | Unset = UNSET


class UpdateLinkTypeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateLinkTypeRequest` as a dict, keyed by its JSON names: methods take either."""

    cardinality: str | None

    description: str | None

    display_name: str | None

    source_property: str | None

    target_property: str | None
