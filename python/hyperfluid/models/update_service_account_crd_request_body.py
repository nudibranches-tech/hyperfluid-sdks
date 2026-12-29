# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateServiceAccountCrdRequestBody(BaseModel):
    """The client settings that can be edited. `client_id` cannot change."""

    enabled: bool

    public_client: bool
    """`true` switches the client to browser flow: it authenticates without a
    secret, and its stored credentials are dropped."""

    redirect_uris: list[str]

    web_origins: list[str]

    description: str | None | Unset = UNSET


class _UpdateServiceAccountCrdRequestBodyParamRequired(t.TypedDict):
    enabled: bool

    public_client: bool
    """`true` switches the client to browser flow: it authenticates without a
    secret, and its stored credentials are dropped."""

    redirect_uris: list[str]

    web_origins: list[str]


class UpdateServiceAccountCrdRequestBodyParam(
    _UpdateServiceAccountCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`UpdateServiceAccountCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
