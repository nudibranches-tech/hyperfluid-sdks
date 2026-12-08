# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .secret_scope import SecretScope, SecretScopeLiteral
    from .secret_type import SecretType, SecretTypeLiteral


@dataclasses.dataclass(kw_only=True)
class CreateSecretRequestBody(BaseModel):
    """The `CreateSecretRequestBody` object."""

    name: str
    """Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10
    segments of at least 3 characters each.

    With `scope: user` this is a **leaf**: the stored name becomes
    `users/<your oidc sub>/<name>`, so the budget left for it is 212
    characters and 8 segments. `users` is a reserved top-level segment and is
    refused in either scope. Every response echoes the full stored name."""

    secret_type: SecretType | SecretTypeLiteral

    value: t.Any
    """The value itself, in the shape `secret_type` calls for: a JSON string
    for `plaintext`, any JSON document for `json`, `{auths: {<registry>:
    {username, password, auth}}}` for `oci_registry_config`, and `{provider,
    token, username?, base_url?}` for `scm_credential`. A value of another
    shape is refused with a `400`. Not the `{type, value}` object the value
    endpoint answers with: that form is still accepted for `plaintext` and
    `json`, for clients written against it, and stored as the bare value."""

    description: str | None | Unset = UNSET

    scope: SecretScope | SecretScopeLiteral | None | Unset = UNSET

    tags: list[str] | None = None


class _CreateSecretRequestBodyParamRequired(t.TypedDict):
    name: str
    """Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10
    segments of at least 3 characters each.

    With `scope: user` this is a **leaf**: the stored name becomes
    `users/<your oidc sub>/<name>`, so the budget left for it is 212
    characters and 8 segments. `users` is a reserved top-level segment and is
    refused in either scope. Every response echoes the full stored name."""

    secret_type: SecretType | SecretTypeLiteral

    value: t.Any
    """The value itself, in the shape `secret_type` calls for: a JSON string
    for `plaintext`, any JSON document for `json`, `{auths: {<registry>:
    {username, password, auth}}}` for `oci_registry_config`, and `{provider,
    token, username?, base_url?}` for `scm_credential`. A value of another
    shape is refused with a `400`. Not the `{type, value}` object the value
    endpoint answers with: that form is still accepted for `plaintext` and
    `json`, for clients written against it, and stored as the bare value."""


class CreateSecretRequestBodyParam(_CreateSecretRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateSecretRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    scope: SecretScope | SecretScopeLiteral | None

    tags: list[str]
