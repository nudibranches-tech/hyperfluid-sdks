# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .llm_key_limit_budget_variant import (
    LlmKeyLimitBudgetVariant,
    LlmKeyLimitBudgetVariantParam,
)
from .llm_key_limit_rate_variant import (
    LlmKeyLimitRateVariant,
    LlmKeyLimitRateVariantParam,
)

LlmKeyLimit: t.TypeAlias = t.Annotated[
    LlmKeyLimitBudgetVariant | LlmKeyLimitRateVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "budget": LlmKeyLimitBudgetVariant,
            "rate": LlmKeyLimitRateVariant,
        },
    ),
]
"""One limit of an API key, and the value asked for.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

LlmKeyLimitParam: t.TypeAlias = (
    LlmKeyLimitBudgetVariantParam | LlmKeyLimitRateVariantParam
)
"""The JSON of a :data:`LlmKeyLimit` variant as a dict, its `type` naming it: methods take either."""
