# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .signing_keys import SigningKeys


@dataclasses.dataclass(kw_only=True)
class DownloadResponse(BaseModel):
    """The `DownloadResponse` object."""

    arch: str

    download_url: str
    """Root-relative; Terraform resolves it against the registry host it queried."""

    filename: str

    os: str

    protocols: list[str]

    shasum: str

    shasums_signature_url: str

    shasums_url: str

    signing_keys: SigningKeys
