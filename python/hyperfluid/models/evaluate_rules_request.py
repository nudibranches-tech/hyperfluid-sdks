# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .evaluate_rules_request_change_variant import (
    EvaluateRulesRequestChangeVariant,
    EvaluateRulesRequestChangeVariantParam,
)
from .evaluate_rules_request_draft_variant import (
    EvaluateRulesRequestDraftVariant,
    EvaluateRulesRequestDraftVariantParam,
)

EvaluateRulesRequest: t.TypeAlias = t.Annotated[
    EvaluateRulesRequestDraftVariant
    | EvaluateRulesRequestChangeVariant
    | UnknownVariant,
    Discriminator(
        "from",
        {
            "draft": EvaluateRulesRequestDraftVariant,
            "change": EvaluateRulesRequestChangeVariant,
        },
    ),
]
"""The version to evaluate: a draft of the creation flow (a version card), or a Change.

Told apart by `from`; a variant this SDK version does not know is an `UnknownVariant`."""

EvaluateRulesRequestParam: t.TypeAlias = (
    EvaluateRulesRequestDraftVariantParam | EvaluateRulesRequestChangeVariantParam
)
"""The JSON of a :data:`EvaluateRulesRequest` variant as a dict, its `from` naming it: methods take either."""
