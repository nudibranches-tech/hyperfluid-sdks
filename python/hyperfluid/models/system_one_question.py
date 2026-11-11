# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .system_one_question_choice_variant import (
    SystemOneQuestionChoiceVariant,
    SystemOneQuestionChoiceVariantParam,
)
from .system_one_question_noul_variant import (
    SystemOneQuestionNoulVariant,
    SystemOneQuestionNoulVariantParam,
)
from .system_one_question_score_variant import (
    SystemOneQuestionScoreVariant,
    SystemOneQuestionScoreVariantParam,
)

SystemOneQuestion: t.TypeAlias = t.Annotated[
    SystemOneQuestionChoiceVariant
    | SystemOneQuestionNoulVariant
    | SystemOneQuestionScoreVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "choice": SystemOneQuestionChoiceVariant,
            "noul": SystemOneQuestionNoulVariant,
            "score": SystemOneQuestionScoreVariant,
        },
    ),
]
"""`instructions` and every description accept a string, an object or an
array; a non-string is read as its JSON text.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

SystemOneQuestionParam: t.TypeAlias = (
    SystemOneQuestionChoiceVariantParam
    | SystemOneQuestionNoulVariantParam
    | SystemOneQuestionScoreVariantParam
)
"""The JSON of a :data:`SystemOneQuestion` variant as a dict, its `type` naming it: methods take either."""
