# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .system_one_answer_choice_variant import SystemOneAnswerChoiceVariant
from .system_one_answer_noul_variant import SystemOneAnswerNoulVariant
from .system_one_answer_score_variant import SystemOneAnswerScoreVariant

SystemOneAnswer: t.TypeAlias = t.Annotated[
    SystemOneAnswerChoiceVariant
    | SystemOneAnswerNoulVariant
    | SystemOneAnswerScoreVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "choice": SystemOneAnswerChoiceVariant,
            "noul": SystemOneAnswerNoulVariant,
            "score": SystemOneAnswerScoreVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
