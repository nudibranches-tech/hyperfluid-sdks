# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvitationCreate(BaseModel):
    """The `InvitationCreate` object."""

    email: str

    roles: list[str] | None = None


class _InvitationCreateParamRequired(t.TypedDict):
    email: str


class InvitationCreateParam(_InvitationCreateParamRequired, total=False):
    """The JSON of :class:`InvitationCreate` as a dict, keyed by its JSON names: methods take either."""

    roles: list[str]
