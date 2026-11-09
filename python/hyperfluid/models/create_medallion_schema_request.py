# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateMedallionSchemaRequest(BaseModel):
    """The `CreateMedallionSchemaRequest` object."""

    name: str

    cdc_enabled: bool | None | Unset = UNSET

    description: str | None | Unset = UNSET

    tier: str | None | Unset = UNSET


class _CreateMedallionSchemaRequestParamRequired(t.TypedDict):
    name: str


class CreateMedallionSchemaRequestParam(
    _CreateMedallionSchemaRequestParamRequired, total=False
):
    """The JSON of :class:`CreateMedallionSchemaRequest` as a dict, keyed by its JSON names: methods take either."""

    cdc_enabled: bool | None

    description: str | None

    tier: str | None
