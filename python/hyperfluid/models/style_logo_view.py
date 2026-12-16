# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .logo_media_type import LogoMediaType


@dataclasses.dataclass(kw_only=True)
class StyleLogoView(BaseModel):
    """A logo as the console shows it: never the raw bytes, a `data:` URL built by the server."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    bytes_: int

    data_url: str

    media_type: LogoMediaType

    sha256: str
