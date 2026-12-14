# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdateUserPoolClientRequest(BaseModel):
    """The client's redirect addresses: what can change without a new client ID."""

    redirect_uris: list[str]

    post_logout_redirect_uris: list[str] | None = None


class _UpdateUserPoolClientRequestParamRequired(t.TypedDict):
    redirect_uris: list[str]


class UpdateUserPoolClientRequestParam(
    _UpdateUserPoolClientRequestParamRequired, total=False
):
    """The JSON of :class:`UpdateUserPoolClientRequest` as a dict, keyed by its JSON names: methods take either."""

    post_logout_redirect_uris: list[str]
