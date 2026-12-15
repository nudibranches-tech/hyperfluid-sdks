# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bluewarp_client_kind import BluewarpClientKind, BluewarpClientKindLiteral
    from .bluewarp_key_algorithm import (
        BluewarpKeyAlgorithm,
        BluewarpKeyAlgorithmLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class OpenVirtualDesktopBluewarpSessionBody(BaseModel):
    """The body of `POST …/bluewarp-sessions`. The two names are read as text so
    a value outside the enums answers its pinned code (`DESKTOP_CLIENT_UNSUPPORTED`,
    `DESKTOP_KEY_INVALID`) at its place in the check order."""

    client: BluewarpClientKind | BluewarpClientKindLiteral

    key_algorithm: BluewarpKeyAlgorithm | BluewarpKeyAlgorithmLiteral

    key_thumbprint: str
    """base64url (no padding) of SHA-256 of the raw public key: 43 characters."""


class OpenVirtualDesktopBluewarpSessionBodyParam(t.TypedDict):
    """The JSON of :class:`OpenVirtualDesktopBluewarpSessionBody` as a dict, keyed by its JSON names: methods take either."""

    client: BluewarpClientKind | BluewarpClientKindLiteral

    key_algorithm: BluewarpKeyAlgorithm | BluewarpKeyAlgorithmLiteral

    key_thumbprint: str
    """base64url (no padding) of SHA-256 of the raw public key: 43 characters."""
