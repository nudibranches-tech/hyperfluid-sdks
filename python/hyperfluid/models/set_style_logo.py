# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .logo_media_type import LogoMediaType, LogoMediaTypeLiteral


@dataclasses.dataclass(kw_only=True)
class SetStyleLogo(BaseModel):
    """The `SetStyleLogo` object."""

    data_base64: str

    media_type: LogoMediaType | LogoMediaTypeLiteral

    revision: int


class SetStyleLogoParam(t.TypedDict):
    """The JSON of :class:`SetStyleLogo` as a dict, keyed by its JSON names: methods take either."""

    data_base64: str

    media_type: LogoMediaType | LogoMediaTypeLiteral

    revision: int
