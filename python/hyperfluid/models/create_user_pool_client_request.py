# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .user_pool_client_kind import UserPoolClientKind, UserPoolClientKindLiteral


@dataclasses.dataclass(kw_only=True)
class CreateUserPoolClientRequest(BaseModel):
    """The `CreateUserPoolClientRequest` object."""

    kind: UserPoolClientKind | UserPoolClientKindLiteral

    name: str

    native: bool | None | Unset = UNSET

    post_logout_redirect_uris: list[str] | None = None

    redirect_uris: list[str] | None = None

    scopes: list[str] | None = None


class _CreateUserPoolClientRequestParamRequired(t.TypedDict):
    kind: UserPoolClientKind | UserPoolClientKindLiteral

    name: str


class CreateUserPoolClientRequestParam(
    _CreateUserPoolClientRequestParamRequired, total=False
):
    """The JSON of :class:`CreateUserPoolClientRequest` as a dict, keyed by its JSON names: methods take either."""

    native: bool | None

    post_logout_redirect_uris: list[str]

    redirect_uris: list[str]

    scopes: list[str]
