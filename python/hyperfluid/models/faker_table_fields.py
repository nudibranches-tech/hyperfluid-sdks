# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .faker_table_field_options import (
        FakerTableFieldOptions,
        FakerTableFieldOptionsParam,
    )


@dataclasses.dataclass(kw_only=True)
class FakerTableFields(BaseModel):
    """The `FakerTableFields` object."""

    field_type: str

    name: str

    generator: str | None = None

    options: FakerTableFieldOptions | None = None


class _FakerTableFieldsParamRequired(t.TypedDict):
    field_type: str

    name: str


class FakerTableFieldsParam(_FakerTableFieldsParamRequired, total=False):
    """The JSON of :class:`FakerTableFields` as a dict, keyed by its JSON names: methods take either."""

    generator: str | None

    options: FakerTableFieldOptions | FakerTableFieldOptionsParam | None
