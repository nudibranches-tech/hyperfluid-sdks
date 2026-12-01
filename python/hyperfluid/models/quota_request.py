# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .custom_limit_field import CustomLimitField, CustomLimitFieldLiteral


@dataclasses.dataclass(kw_only=True)
class QuotaRequest(BaseModel):
    """A higher value for one limit of the organization's plan."""

    field: CustomLimitField

    requested: int
    """The value asked for, at least 1 and within the width of the field."""


class QuotaRequestParam(t.TypedDict):
    """The JSON of :class:`QuotaRequest` as a dict, keyed by its JSON names: methods take either."""

    field: CustomLimitField | CustomLimitFieldLiteral

    requested: int
    """The value asked for, at least 1 and within the width of the field."""
