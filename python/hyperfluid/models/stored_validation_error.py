# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .rule_id import RuleId


@dataclasses.dataclass(kw_only=True)
class StoredValidationError(BaseModel):
    """The stored and served form of a [`ValidationError`] (the run row's
    `validation_errors`): the same two strings, readable back."""

    pointer: str

    rule: RuleId
