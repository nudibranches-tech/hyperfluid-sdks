# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .security_policy_value_bool_variant import SecurityPolicyValueBoolVariant
from .security_policy_value_choice_variant import SecurityPolicyValueChoiceVariant
from .security_policy_value_string_list_variant import (
    SecurityPolicyValueStringListVariant,
)

SecurityPolicyValue: t.TypeAlias = t.Annotated[
    SecurityPolicyValueBoolVariant
    | SecurityPolicyValueChoiceVariant
    | SecurityPolicyValueStringListVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "bool": SecurityPolicyValueBoolVariant,
            "choice": SecurityPolicyValueChoiceVariant,
            "string_list": SecurityPolicyValueStringListVariant,
        },
    ),
]
"""A policy value, tagged with its kind so a stored value that no longer
matches its policy's kind is detected instead of misread.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
