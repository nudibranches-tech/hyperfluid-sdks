# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConditionRequestAttributeEqualsVariant(BaseModel):
    """Applies only if the request context carries attribute `key` with `value`
    among its values — attributes projected from the call's own payload at
    decision time (e.g. a secret's `secret_type`, or one of its `tag`s)."""

    key: str

    kind: t.Literal["request_attribute_equals"] = "request_attribute_equals"

    value: str


class ConditionRequestAttributeEqualsVariantParam(t.TypedDict):
    """The JSON of :class:`ConditionRequestAttributeEqualsVariant` as a dict, keyed by its JSON names: methods take either."""

    key: str

    kind: t.Literal["request_attribute_equals"]

    value: str
