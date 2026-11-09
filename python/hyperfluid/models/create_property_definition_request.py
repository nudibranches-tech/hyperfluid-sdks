# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreatePropertyDefinitionRequest(BaseModel):
    """The `CreatePropertyDefinitionRequest` object."""

    api_name: str

    data_type: str

    display_name: str

    description: str | None | Unset = UNSET

    is_primary_key: bool | None = None

    is_title: bool | None = None

    source_column: str | None | Unset = UNSET


class _CreatePropertyDefinitionRequestParamRequired(t.TypedDict):
    api_name: str

    data_type: str

    display_name: str


class CreatePropertyDefinitionRequestParam(
    _CreatePropertyDefinitionRequestParamRequired, total=False
):
    """The JSON of :class:`CreatePropertyDefinitionRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    is_primary_key: bool

    is_title: bool

    source_column: str | None
