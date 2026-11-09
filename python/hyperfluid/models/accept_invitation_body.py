# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AcceptInvitationBody(BaseModel):
    """The `AcceptInvitationBody` object."""


class AcceptInvitationBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`AcceptInvitationBody` as a dict, keyed by its JSON names: methods take either."""
