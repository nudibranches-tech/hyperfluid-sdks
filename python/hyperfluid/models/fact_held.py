# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ygg_rule_condition import YggRuleCondition


@dataclasses.dataclass(kw_only=True)
class FactHeld(BaseModel):
    """The fact that made a rule fire, with the items of the new version it is about: the parts,
    resources or models that are new or changed, the cost, nothing for a yes/no fact."""

    condition: YggRuleCondition

    items: list[str]
