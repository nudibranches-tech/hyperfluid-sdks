# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .channel_kind import ChannelKind, ChannelKindLiteral
    from .matrix_channel_body import MatrixChannelBody, MatrixChannelBodyParam


@dataclasses.dataclass(kw_only=True)
class ChannelBody(BaseModel):
    """The `ChannelBody` object."""

    kind: ChannelKind | ChannelKindLiteral

    name: str

    enabled: bool | None = None

    matrix: MatrixChannelBody | MatrixChannelBodyParam | None | Unset = UNSET

    recipients: list[str] | None = None

    url: str | None | Unset = UNSET
    """Webhook kinds only, rejected for email. Required on create; on update,
    omitting it keeps the stored URL — reads never return it in full, so a
    caller cannot echo it back."""


class _ChannelBodyParamRequired(t.TypedDict):
    kind: ChannelKind | ChannelKindLiteral

    name: str


class ChannelBodyParam(_ChannelBodyParamRequired, total=False):
    """The JSON of :class:`ChannelBody` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool

    matrix: MatrixChannelBody | MatrixChannelBodyParam | None

    recipients: list[str]

    url: str | None
    """Webhook kinds only, rejected for email. Required on create; on update,
    omitting it keeps the stored URL — reads never return it in full, so a
    caller cannot echo it back."""
