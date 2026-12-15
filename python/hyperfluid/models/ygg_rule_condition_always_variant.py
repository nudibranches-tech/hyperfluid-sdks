# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggRuleConditionAlwaysVariant(BaseModel):
    """Every version."""

    type: t.Literal["always"] = "always"


class YggRuleConditionAlwaysVariantParam(t.TypedDict):
    """The JSON of :class:`YggRuleConditionAlwaysVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["always"]
