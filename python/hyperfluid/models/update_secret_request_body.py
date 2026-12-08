# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateSecretRequestBody(BaseModel):
    """The `UpdateSecretRequestBody` object."""

    description: str | None | Unset = UNSET
    """`null` clears the description; absent keeps the current value."""

    scm_token: str | None | Unset = UNSET
    """Rotate the token of an `scm_credential` secret and keep everything else
    it holds (provider, username, instance URL, environment). Write-only:
    the browser never reads the stored credential back, so a rotation does
    not need to rebuild the object it replaces. Mutually exclusive with
    `value`, accepted alone, and only for `scm_credential` secrets. 1 to
    4096 bytes with no whitespace or control characters."""

    tags: list[str] | None | Unset = UNSET

    value: t.Any = None
    """A new value, in the shape the secret's type calls for (see the create
    request); a value of another shape is refused with a `400`."""


class UpdateSecretRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateSecretRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """`null` clears the description; absent keeps the current value."""

    scm_token: str | None
    """Rotate the token of an `scm_credential` secret and keep everything else
    it holds (provider, username, instance URL, environment). Write-only:
    the browser never reads the stored credential back, so a rotation does
    not need to rebuild the object it replaces. Mutually exclusive with
    `value`, accepted alone, and only for `scm_credential` secrets. 1 to
    4096 bytes with no whitespace or control characters."""

    tags: list[str] | None

    value: t.Any
    """A new value, in the shape the secret's type calls for (see the create
    request); a value of another shape is refused with a `400`."""
