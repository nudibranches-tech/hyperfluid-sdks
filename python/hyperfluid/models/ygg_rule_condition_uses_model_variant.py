# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggRuleConditionUsesModelVariant(BaseModel):
    """The app uses an AI model; with `external_only`, only a model of an outside provider counts."""

    type: t.Literal["uses_model"] = "uses_model"

    external_only: bool | None = None


class _YggRuleConditionUsesModelVariantParamRequired(t.TypedDict):
    type: t.Literal["uses_model"]


class YggRuleConditionUsesModelVariantParam(
    _YggRuleConditionUsesModelVariantParamRequired, total=False
):
    """The JSON of :class:`YggRuleConditionUsesModelVariant` as a dict, keyed by its JSON names: methods take either."""

    external_only: bool
