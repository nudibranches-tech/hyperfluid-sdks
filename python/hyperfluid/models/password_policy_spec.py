# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PasswordPolicySpec(BaseModel):
    """The `PasswordPolicySpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "min_length": "minLength",
    }

    min_length: int | None = None


class PasswordPolicySpecParam(t.TypedDict, total=False):
    """The JSON of :class:`PasswordPolicySpec` as a dict, keyed by its JSON names: methods take either."""

    minLength: int | None
