# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mfa_mode import MfaMode, MfaModeLiteral


@dataclasses.dataclass(kw_only=True)
class MfaSpec(BaseModel):
    """The `MfaSpec` object."""

    mode: MfaMode | None = None


class MfaSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`MfaSpec` as a dict, keyed by its JSON names: methods take either."""

    mode: MfaMode | MfaModeLiteral | None
