# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetMcpCredentialBody(BaseModel):
    """A new credential, for the target the caller saw."""

    target_generation: int
    """`target_generation` of the screen the token was typed in. Another current
    value refuses it: the token would go to another address."""

    token: str
    """Sent as `Authorization: Bearer`. Never answered back."""


class SetMcpCredentialBodyParam(t.TypedDict):
    """The JSON of :class:`SetMcpCredentialBody` as a dict, keyed by its JSON names: methods take either."""

    target_generation: int
    """`target_generation` of the screen the token was typed in. Another current
    value refuses it: the token would go to another address."""

    token: str
    """Sent as `Authorization: Bearer`. Never answered back."""
