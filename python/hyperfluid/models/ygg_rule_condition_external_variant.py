# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggRuleConditionExternalVariant(BaseModel):
    """A part of the app is exposed on its public route (a `web` part, which the deploy exposes):
    it is reachable from outside the organization."""

    type: t.Literal["external"] = "external"


class YggRuleConditionExternalVariantParam(t.TypedDict):
    """The JSON of :class:`YggRuleConditionExternalVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["external"]
