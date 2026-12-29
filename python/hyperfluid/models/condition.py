# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .condition_principal_attribute_equals_variant import (
    ConditionPrincipalAttributeEqualsVariant,
    ConditionPrincipalAttributeEqualsVariantParam,
)
from .condition_request_attribute_equals_variant import (
    ConditionRequestAttributeEqualsVariant,
    ConditionRequestAttributeEqualsVariantParam,
)

Condition: t.TypeAlias = t.Annotated[
    ConditionPrincipalAttributeEqualsVariant
    | ConditionRequestAttributeEqualsVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "principal_attribute_equals": ConditionPrincipalAttributeEqualsVariant,
            "request_attribute_equals": ConditionRequestAttributeEqualsVariant,
        },
    ),
]
"""An optional predicate that gates whether a grant applies, evaluated at
decision time against the principal's attributes (ABAC) or the request
context derived from the call's payload.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

ConditionParam: t.TypeAlias = (
    ConditionPrincipalAttributeEqualsVariantParam
    | ConditionRequestAttributeEqualsVariantParam
)
"""The JSON of a :data:`Condition` variant as a dict, its `kind` naming it: methods take either."""
