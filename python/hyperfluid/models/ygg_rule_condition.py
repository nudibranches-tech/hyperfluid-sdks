# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .ygg_rule_condition_adds_resource_variant import (
    YggRuleConditionAddsResourceVariant,
    YggRuleConditionAddsResourceVariantParam,
)
from .ygg_rule_condition_always_variant import (
    YggRuleConditionAlwaysVariant,
    YggRuleConditionAlwaysVariantParam,
)
from .ygg_rule_condition_external_variant import (
    YggRuleConditionExternalVariant,
    YggRuleConditionExternalVariantParam,
)
from .ygg_rule_condition_over_budget_variant import (
    YggRuleConditionOverBudgetVariant,
    YggRuleConditionOverBudgetVariantParam,
)
from .ygg_rule_condition_uses_model_variant import (
    YggRuleConditionUsesModelVariant,
    YggRuleConditionUsesModelVariantParam,
)

YggRuleCondition: t.TypeAlias = t.Annotated[
    YggRuleConditionExternalVariant
    | YggRuleConditionUsesModelVariant
    | YggRuleConditionAddsResourceVariant
    | YggRuleConditionOverBudgetVariant
    | YggRuleConditionAlwaysVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "external": YggRuleConditionExternalVariant,
            "uses_model": YggRuleConditionUsesModelVariant,
            "adds_resource": YggRuleConditionAddsResourceVariant,
            "over_budget": YggRuleConditionOverBudgetVariant,
            "always": YggRuleConditionAlwaysVariant,
        },
    ),
]
"""What a version touches that a rule may ask about. Named `YggRuleCondition` in the API: another
schema of the console is called `Condition`.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

YggRuleConditionParam: t.TypeAlias = (
    YggRuleConditionExternalVariantParam
    | YggRuleConditionUsesModelVariantParam
    | YggRuleConditionAddsResourceVariantParam
    | YggRuleConditionOverBudgetVariantParam
    | YggRuleConditionAlwaysVariantParam
)
"""The JSON of a :data:`YggRuleCondition` variant as a dict, its `type` naming it: methods take either."""
