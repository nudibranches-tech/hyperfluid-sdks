# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ygg_resource_kind import YggResourceKind, YggResourceKindLiteral


@dataclasses.dataclass(kw_only=True)
class YggRuleConditionAddsResourceVariant(BaseModel):
    """The app has a resource of this kind (a database, a bucket, a secret, a model)."""

    kind: YggResourceKind

    type: t.Literal["adds_resource"] = "adds_resource"


class YggRuleConditionAddsResourceVariantParam(t.TypedDict):
    """The JSON of :class:`YggRuleConditionAddsResourceVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: YggResourceKind | YggResourceKindLiteral

    type: t.Literal["adds_resource"]
