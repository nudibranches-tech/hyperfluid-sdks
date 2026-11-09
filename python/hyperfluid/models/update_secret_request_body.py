# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateSecretRequestBody(BaseModel):
    """The `UpdateSecretRequestBody` object."""

    description: str | None | Unset = UNSET
    """`null` clears the description; absent keeps the current value."""

    tags: list[str] | None | Unset = UNSET

    value: t.Any = None


class UpdateSecretRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateSecretRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """`null` clears the description; absent keeps the current value."""

    tags: list[str] | None

    value: t.Any
