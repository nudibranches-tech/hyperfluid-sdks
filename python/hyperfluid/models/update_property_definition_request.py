# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdatePropertyDefinitionRequest(BaseModel):
    """PATCH semantics are COALESCE-based: an absent/`null` field is left
    unchanged, and a nullable field (`description`, `source_column`) cannot be
    cleared back to `NULL` via PATCH — remapping a property away from a
    physical column is delete+recreate for now."""

    data_type: str | None | Unset = UNSET

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    is_primary_key: bool | None | Unset = UNSET

    is_title: bool | None | Unset = UNSET

    source_column: str | None | Unset = UNSET


class UpdatePropertyDefinitionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdatePropertyDefinitionRequest` as a dict, keyed by its JSON names: methods take either."""

    data_type: str | None

    description: str | None

    display_name: str | None

    is_primary_key: bool | None

    is_title: bool | None

    source_column: str | None
