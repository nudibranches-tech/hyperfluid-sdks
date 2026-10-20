# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecurityPolicyValueStringListVariant(BaseModel):
    """The `SecurityPolicyValueStringListVariant` object."""

    type: t.Literal["string_list"] = "string_list"

    value: list[str]
